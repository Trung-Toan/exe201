import { Routes } from '@angular/router';

export const routes: Routes = [
    { path: '', redirectTo: 'user', pathMatch: 'full' },
    {
        path: "user", 
        loadComponent: () => import('./features/page/user-list/user-list.component')
            .then(m => m.UserListComponent)
    },
    {
        path: "user/create", 
        loadComponent: () => import('./features/page/user-create/user-create.component')
            .then(m => m.UserCreateComponent)
    },
    {
        path: "user/:userId", 
        loadComponent: () => import('./features/page/user-detail/user-detail.component')
            .then(m => m.UserDetailComponent)
    }, 
    { path: '**', redirectTo: 'user' }
];
