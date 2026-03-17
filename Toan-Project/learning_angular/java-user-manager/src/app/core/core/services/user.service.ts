import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { User } from '../../../shared/models/user.model';

@Injectable({
  providedIn: 'root',
})
export class UserService {
  private readonly API_URL = 'https://6973181fb5f46f8b58261e68.mockapi.io/api/user';

  constructor(private http: HttpClient) { } 

  getAllUsers(): Observable<User[]> {
    return this.http.get<User[]>(this.API_URL);
  }

  getUserById (id: string): Observable<User> {
    return this.http.get<User> (`${this.API_URL}/${id}`);
  }

  createUser(user: Partial<User>): Observable<User> {
    return this.http.post<User> (this.API_URL, user);
  }

  updateUser (id: string, data: Partial<User>): Observable<User> {
    return this.http.patch<User> (`${this.API_URL}/${id}`, data);
  }

  deleteUser (id: string): Observable<void> {
    return this.http.delete<void> (`${this.API_URL}/${id}`);
  }
}
