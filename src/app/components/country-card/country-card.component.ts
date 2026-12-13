import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-country-card',
  templateUrl: './country-card.component.html',
  styleUrl: './country-card.component.scss'
})
export class CountryCardComponent {
  @Input() country = '';
  @Input() entries = 0;
  @Input() medals = 0;
  @Input() athletes = 0;



}
