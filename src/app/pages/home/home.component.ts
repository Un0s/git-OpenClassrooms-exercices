import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { HeaderKpi } from 'src/app/components/header/header-kpi';
import { DataService } from 'src/app/services/data.service';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss'],
})
export class HomeComponent implements OnInit {
  titlePage: string = 'Olympic Games Dashboard';

  kpis: HeaderKpi[] = [];
  chartCountryIds: number[] = [];
  chartCountries: string[] = [];
  chartMedals: number[] = [];
  errorMessage = '';

  public totalCountries: number = 0
  public totalJOs: number = 0
  public hasData: boolean = false;

  constructor(private readonly router: Router,
    private readonly dataService: DataService) { }

  ngOnInit(): void {
    this.errorMessage = '';

    try {
      const countries = this.dataService.getOlympicData();
      this.hasData = countries.length > 0;
      if (!this.hasData) {
        this.kpis = [];
        return;
      }

      this.kpis = [
        { label: 'Number of countries', value: countries.length },
        {
          label: 'Number of JOs',
          value: new Set(
            countries.flatMap(country =>
              country.participations.map(participation => participation.year)
            )
          ).size,
        },
      ];
      this.chartCountryIds = countries.map(country => country.id);
      this.chartCountries = countries.map(country => country.country);
      this.chartMedals = countries.map(country =>
        country.participations.reduce(
          (total, participation) => total + participation.medalsCount,
          0
        )
      );
    } catch (error: unknown) {
      console.error('Dashboard data loading failed', error);
      this.hasData = false;
      this.kpis = [];
      this.errorMessage = 'Impossible de charger le tableau de bord. Réessayez plus tard.';
    }
  }


  onCountrySelected(countryId: number): void {
    void this.router.navigate(['country', countryId]);
  }
}

