/**
 * CompetitionSalesRatingOverviewWidget
 *
 * @author Sreeraj Rajappan
 * @since 11-01-2019
 */
Ext.define('SDSC.community.widgets.competition.CompetitionSalesRatingOverviewWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscCompetitionSalesRatingOverviewWidget',

	requires: [
		'BC.ToMetadata',
		'BC.data.Store',
		'BC.field.ComboBox',
		'BC.field.LocalizedEnumCombo',
		'Ext.chart.CartesianChart',
		'Ext.chart.axis.Category',
		'Ext.chart.axis.Numeric',
		'Ext.chart.interactions.ItemHighlight',
		'Ext.chart.series.Bar',
		'Ext.data.proxy.Memory',
		'Ext.field.Display',
		'Ext.field.Radio',
		'Ext.form.FieldSet',
		'Ext.form.Panel',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.sales.SalesRatingOverviewItemOTOModel'
	],

	viewModel: { type: 'sdscCompetitionSalesRatingOverviewWidgetViewModel' },
	controller: 'sdscCompetitionSalesRatingOverviewWidgetController',

	listeners: {
		refresh: 'onRefresh'
	},

	flex: { grow: 1 },

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'formpanel',
			reference: 'salesRatingFilterFormPanel',
			layout: 'vbox',
			hidden: false,
			bind: {
				hidden: '{isSalesRatingFiltersHidden}'
			},
			cls: 'default-margin',
			padding: 0,
			items: [
				{
					xtype: 'component',
					html: SDSC.i18n.text.AUSWAHL__ANZEIGE___GRUPPE,
					padding: '0 0 8 0'
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox'
					},
					items: [
						{
							xtype: 'bcLocalizedEnumCombo',
							reference: 'salesRatingFilterTypeCombo',
							width: 250,
							placeholder: SDSC.i18n.text.BITTE_TREFFEN_SIE_EINE_AUSWAHL_,
							valueField: BC.ToMetadata.LocalizedEnumOTO.fields.id.name,
							displayField: BC.ToMetadata.LocalizedEnumOTO.fields.text.name,
							enumName: SDSC.EnumMetadata.sales.SalesRatingFilterType.systemName,
							//margin: '0 10 0 0',
							required: true,
							forceSelection: true,
							bind: {
								selection: '{salesRatingFilterTypeSelection}',
								value: '{salesRatingFilterType}'
							},
							listeners: {
								change: 'onSalesRatingFilterTypeChange'
							}
						},
						{
							xtype: 'bcLocalizedEnumCombo',
							reference: 'saleRatingCarBrandFilterCombo',
							width: 250,
							placeholder: SDSC.i18n.text.BITTE_TREFFEN_SIE_EINE_AUSWAHL_,
							valueField: BC.ToMetadata.LocalizedEnumOTO.fields.id.name,
							displayField: BC.ToMetadata.LocalizedEnumOTO.fields.text.name,
							enumName: SDSC.EnumMetadata.sales.SaleRatingCarBrandFilter.systemName,
							margin: '0 10 0 30',
							required: true,
							forceSelection: true,
							bind: {
								selection: '{saleRatingCarBrandFilterSelection}',
								value: '{saleRatingCarBrandFilter}'
							}
						},
						{
							flex: { grow: 1 }
						},
						{
							xtype: 'button',
							text: SDSC.i18n.text.FILTER_ANWENDEN,
							handler: 'applyFilter',
							ui: 'action round large grey',
							margin: '0 10 0 0',
							height: 32,
							disabled: true,
							bind: {
								disabled: '{isFilterButtonDisabled}'
							}
						},
						{
							xtype: 'button',
							text: SDSC.i18n.text.FILTER_ZURUCKSETZEN1,
							height: 32,
							handler: 'resetFilter',
							ui: 'action round large grey'
						}
					]
				},
				{
					xtype: 'container',
					layout: 'hbox',
					hidden: true,
					bind: {
						hidden: '{isSalesmanComboHidden}'
					},
					defaults: {
						width: 250,
						height: 32
					},
					items: [
						{
							xtype: 'bcComboBox',
							reference: 'salesmanGroupCombo',
							placeholder: SDSC.i18n.text.BITTE_TREFFEN_SIE_EINE_AUSWAHL_,
							valueField: BC.ToMetadata.LocalizedEnumOTO.fields.id.name,
							displayField: BC.ToMetadata.LocalizedEnumOTO.fields.text.name,
							required: true,
							forceSelection: true,
							hidden: true,
							bind: {
								store: '{salesmanGroupStore}',
								hidden: '{isSalesmanComboHidden}',
								disabled: '{isSalesmanComboHidden}',
								value: '{salesRatingOverviewData.selectedSalesmanGroupDefinition}'
							}
						},
						{
							xtype: 'bcComboBox',
							reference: 'districtListCombo',
							valueField: BC.ToMetadata.LocalizedEnumOTO.fields.id.name,
							displayField: BC.ToMetadata.LocalizedEnumOTO.fields.text.name,
							placeholder: SDSC.i18n.text.BITTE_TREFFEN_SIE_EINE_AUSWAHL_,
							margin: '0 0 0 30',
							//queryParam: 'likeString',
							required: true,
							forceSelection: true,
							hidden: true,
							bind: {
								store: '{districtListStore}',
								hidden: '{isDistrictComboHidden}',
								disabled: '{isDistrictComboHidden}',
								value: '{salesRatingOverviewData.selectedDistrict}'
							}
						},
						{
							xtype: 'bcComboBox',
							reference: 'regionListCombo',
							valueField: BC.ToMetadata.LocalizedEnumOTO.fields.id.name,
							displayField: BC.ToMetadata.LocalizedEnumOTO.fields.text.name,
							placeholder: SDSC.i18n.text.BITTE_TREFFEN_SIE_EINE_AUSWAHL_,
							margin: '0 0 0 30',
							//queryParam: 'likeString',
							required: true,
							forceSelection: true,
							hidden: true,
							bind: {
								store: '{regionListStore}',
								value: '{salesRatingOverviewData.selectedRegion}',
								hidden: '{isRegionComboHidden}',
								disabled: '{isRegionComboHidden}'
							}
						}
					]
				}
			]
		},
		{
			xtype: 'component',
			cls: 'section-separator',
			hidden: true,
			bind: {
				hidden: '{isSalesRatingFiltersHidden}'
			}
		},
		{
			xtype: 'fieldset',
			margin: '5 0',
			padding: '0 15',
			layout: {
				type: 'vbox'
			},
			items: [
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						{
							xtype: 'displayfield',
							labelCls: 'x-label-el align-radio-label-middle',
							margin: '0 15 0 0',
							label: SDSC.i18n.text.ANSICHT
						},
						{
							xtype: 'radiofield',
							name: 'salesRatingType',
							labelCls: 'x-label-el align-radio-label-middle',
							labelAlign: 'right',
							value: SDSC.EnumMetadata.sales.SalesRatingType.constants.DEVELOPMENT.name,
							label: SDSC.i18n.text.EINZELWERTE,
							checked: true,
							listeners: {
								check: 'onSalesRatingTypeCheck'
							},
							bind: {
								checked: '{salesRatingTypeDevelopment}'
							}
						},
						{
							xtype: 'radiofield',
							name: 'salesRatingType',
							labelCls: 'x-label-el align-radio-label-middle',
							labelAlign: 'right',
							value: SDSC.EnumMetadata.sales.SalesRatingType.constants.CUMULATIVE.name,
							label: SDSC.i18n.text.KUMULIERT,
							listeners: {
								check: 'onSalesRatingTypeCheck'
							},
							bind: {
								checked: '{!salesRatingTypeDevelopment}'
							}
						}
					]
				}
			]
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'fieldset',
			margin: '0 0 10 0',
			layout: {
				type: 'vbox'
			},
			bind: {
				title: '<div class="title-centered">' + '{salesCompetitionSubTitle}' + '</div>'
			},
			items: [
				{
					xtype: 'cartesian',
					height: 350,
					animation: false,
					reference: 'salesOverviewChart',
					insetPadding: '20 10',
					store: {
						type: 'bcStore',
						model: 'SDSC.modelGen.sales.SalesRatingOverviewItemOTOModel',
						proxy: {
							type: 'memory'
						}
					},
					legend: {
						docked: 'right'
					},
					interactions: ['itemhighlight'],
					series: [{
						type: 'bar',
						xField: 'evaluationPeriod',
						yField: ['comparedSaleCount', 'currentSaleCount'],
						stacked: false,
						bind: {
							title: '{evaluationPeriod}'
						},
						style: {
							minGapWidth: 15
						},
						tooltip: {
							trackMouse: true,
							renderer: 'onBarTipRender'
						}
					}],
					axes: [{
						type: 'numeric',
						position: 'left',
						majorTickSteps: 2,
						grid: true,
						minimum: 0
					}, {
						type: 'category',
						position: 'bottom',
						fields: 'evaluationPeriod'
					}]
				}
			]
		}
	]
});
