import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { OlympicService } from 'src/app/services/olympic.service';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss'],
})
export class HomeComponent implements OnInit {
  chartCountries: string[] = [];
  chartMedals: number[] = [];

  public totalCountries: number = 0
  public totalJOs: number = 0
  titlePage: string = "Medals per Country";

  constructor(private router: Router, private olympicService: OlympicService) { }

  ngOnInit() {
    this.olympicService.getOlympicData().subscribe(
      (data) => {
        if (data && data.length > 0) {
          this.totalJOs = new Set(
            data.flatMap(country =>
              country.participations.map(participation => participation.year)
            )
          ).size;
          this.totalCountries = data.length;
          this.chartCountries = data.map(country => country.country);
          this.chartMedals = data.map(country => country.participations.reduce(
            (total, participation) => total + participation.medalsCount, 0));
        }
      }
    )
  }


  onCountrySelected(country: string) {
    void this.router.navigate(['country', country]);
  }
}

