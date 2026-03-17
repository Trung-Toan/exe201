import { Component, OnInit, computed, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { UserService } from '../../../core/core/services/user.service';
import { User } from '../../../shared/models/user.model';
import { UserSearch } from '../../../components/user-search/user-search';

@Component({
  selector: 'app-user-list',
  standalone: true,
  imports: [CommonModule, RouterLink, UserSearch],
  templateUrl: './user-list.html',
  styleUrl: './user-list.css',
})
export class UserListComponent implements OnInit {
  // Dùng inject để code gọn gàng hơn
  private userService = inject(UserService);
  private router = inject(Router);

  // Quản lý State bằng Signal
  private usersState = signal<User[]>([]);

  // Trạng thái Loading
  loading = signal<boolean>(false);

  searchTerm = signal('');

  onHandleSearch(value: string) {
    this.searchTerm.set(value);
  }

  // Tự động lọc danh sách khi searchTerm thay đổi
  filteredUsers = computed(() => {
    const term = this.searchTerm().toLowerCase();
    return this.usersState().filter((u) => u.name.toLowerCase().includes(term));
  });

  // Chế độ Read-only để HTML sử dụng an toàn
  users = this.usersState.asReadonly();

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {
    this.loading.set(true);
    this.userService.getAllUsers().subscribe({
      next: (data) => {
        this.usersState.set(data);
        this.loading.set(false);
      },
      error: (err) => {
        console.error('Lỗi lấy data:', err);
        this.loading.set(false);
      },
    });
  }

  addNewUser(): void {
    this.router.navigate(['/user/create']);
  }

  viewDetails(userId: string): void {
    this.router.navigate(['/user', userId]);
  }

  editUser(userId: string): void {
    this.router.navigate(['/user/edit', userId]);
  }

  deleteUser(userId: string): void {
    if (confirm('Toàn có chắc muốn xóa user này?')) {
      this.userService.deleteUser(userId).subscribe({
        next: () => {
          // THỰC TẾ DỰ ÁN LỚN: Xóa tại chỗ trong mảng local
          this.usersState.update((list) => list.filter((u) => u.id !== userId));
          alert('Xóa thành công (UI đã cập nhật ngay lập tức)');
        },
        error: (err) => {
          console.error(err);
          alert('Xóa thất bại từ phía Server');
        },
      });
    }
  }
}
