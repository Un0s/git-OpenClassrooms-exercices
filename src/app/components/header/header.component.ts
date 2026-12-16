import { Component, Input } from '@angular/core';
import { HeaderKpi } from './header-kpi';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './header.component.html',
  styleUrl: './header.component.scss'
})
export class HeaderComponent {
  @Input() title = '';
  @Input() kpis: HeaderKpi[] = [];
  @Input() highlightTitle = false;
  @Input() compactKpis = false;

}
