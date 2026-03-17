import { Component, input, output} from '@angular/core';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { debounceTime, distinctUntilChanged } from 'rxjs';

@Component({
  selector: 'app-user-search',
  imports: [ReactiveFormsModule],
  templateUrl: './user-search.html',
  styles: ``,
})
export class UserSearch {
  placeholder = input<string> ("Tìm kiếm người dùng...");
  searchChanged = output<string>();
  searchControl = new FormControl("");

  constructor() {
    // Lắng nghe thay đổi, đợi người dùng gõ xong (400ms) mới phát sự kiện
    this.searchControl.valueChanges.pipe(
      debounceTime(400),
      distinctUntilChanged()
    ).subscribe(value => {
      this.searchChanged.emit(value || "");
    })
  }

  cleanSearch(){
    this.searchControl.setValue("");
  }
}
