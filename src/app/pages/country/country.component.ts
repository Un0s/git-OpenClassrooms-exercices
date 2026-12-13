import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, ParamMap } from '@angular/router';
import { DataService } from 'src/app/services/data.service';


@Component({
  selector: 'app-country',
  templateUrl: './country.component.html',
  styleUrls: ['./country.component.scss']
})
export class CountryComponent implements OnInit {
  chartYears: number[] = [];
  chartMedals: number[] = [];

  public titlePage: string = '';
  public totalEntries: number = 0;
  public totalMedals: number = 0;
  public totalAthletes: number = 0;
  public error!: string;


  constructor(private route: ActivatedRoute,
    private dataService: DataService
  ) {
  }

  ngOnInit() {
    let countryName: string | null = null
    this.route.paramMap.subscribe((param: ParamMap) => countryName = param.get('countryName'));
    const data = this.dataService.getOlympicData();
    if (data && data.length > 0) {
      const selectedCountry = data.find(item => item.country === countryName);
      if (!selectedCountry) {
        this.error = `Pays introuvable : ${countryName ?? ''}`;
        return;
      }
      this.titlePage = selectedCountry.country;
      const participations = selectedCountry.participations;
      this.totalEntries = participations.length;

      this.totalAthletes = participations.reduce(
        (total, participation) => total + participation.athleteCount,
        0
      );
      this.chartYears = selectedCountry.participations.map(
        participation => participation.year
      );
      this.chartMedals = selectedCountry.participations.map(
        participation => participation.medalsCount
      );

      this.totalMedals = this.chartMedals.reduce((total, medals) => total + medals, 0);

    }
  }
}