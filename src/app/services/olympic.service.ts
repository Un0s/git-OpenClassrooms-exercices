import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { OlympicCountry } from '../models/olympic-country';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class OlympicService {
  private olympicUrl = './assets/mock/olympic.json';

  constructor(private httpClient: HttpClient) { }

  getOlympicData(): Observable<OlympicCountry[]> {
    return this.httpClient.get<OlympicCountry[]>(this.olympicUrl);
  }
}
