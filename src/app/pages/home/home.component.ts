import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { DataService } from 'src/app/services/data.service';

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

  constructor(private readonly router: Router, private readonly dataService: DataService) { }

  ngOnInit() {
    const data = this.dataService.getOlympicData();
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


  onCountrySelected(country: string) {
    void this.router.navigate(['country', country]);
  }
}

