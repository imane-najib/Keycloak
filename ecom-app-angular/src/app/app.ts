import {Component, OnInit, signal} from '@angular/core';
import {KeycloakService} from 'keycloak-angular';
import {KeycloakProfile} from 'keycloak-js';


@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.css',
})
export class App implements OnInit{
  protected readonly title = signal('ecom-app-angular');
  public profile! :KeycloakProfile;
  constructor(public keycloak: KeycloakService) {
  }

  ngOnInit(): void {
       if (this.keycloak.isLoggedIn()){
         this.keycloak.loadUserProfile().then(profile => {
           this.profile = profile;
         })
       }
    }
   async  handleLogin() {
    await this.keycloak.login(
      {
        redirectUri: window.location.origin
      }
    );
  }

   handleLogout() {
    this.keycloak.logout(window.location.origin);
  }
}
