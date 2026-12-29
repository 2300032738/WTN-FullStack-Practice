import { Component } from '@angular/core';
import { HeaderComponent } from './header.component';
import { FooterComponent } from './footer.component';
import { HomeComponent } from './home.component';
import { StudentComponent } from './student.component';

@Component({
  selector: 'app-root',
  imports: [HeaderComponent, FooterComponent, HomeComponent, StudentComponent],
  template: `
    <app-header />
    <app-home />
    <app-student />
    <app-footer />
  `,
})
export class AppComponent {}
