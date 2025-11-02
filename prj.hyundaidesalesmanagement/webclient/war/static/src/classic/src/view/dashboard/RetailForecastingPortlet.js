/**
 * Retail Forecasting Portlet controller
 *
 * @author rulda
 * @since cca 1-Jan-2021
 */

// const Color = Ext.define(null, {
// 		extend: 'Ext.data.Model',
// 		fields: ['name']
// 	});

const barColors = ['#00ff00', '#aaffaa', '#ff0000'];

Ext.define('HDSM.view.dashboard.RetailForecastingPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.hdsmRetailForecastingPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.i18n',
		'BC.i18n.Localizator',
		'Ext.chart.CartesianChart',
		'Ext.chart.axis.Category3D',
		'Ext.chart.axis.Numeric3D',
		'Ext.chart.series.Bar3D',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.modelGen.retailforecast.PortletGraphBarItemOTOModel',
		'HDSM.view.dashboard.RetailForecastingPortletController',
		'HDSM.view.dashboard.RetailForecastingPortletViewModel'
	],

	uses: [
		'HDSM.view.retailforecasting.RetailForecastingUebersichtTab'
	],


	viewTemplate: {
		controller: 'hdsmRetailForecastingPortletController',
		viewModel: {
			type: 'hdsmRetailForecastingPortletViewModel'
		},

		getRetailForecastingBrowseTabConfig: function () {
			return {
				xtype: 'hdsmRetailForecastingUebersichtTab',
			};
		},

		collapsible: true,
		resizingTools: true,

		autoHeight: true,
		width: 450,
		minHeight: 500,

		title: 'Retail Forecasting',

		items: [
			{

				xtype: 'container',
				width: '100%',
				layout: {
					type: 'vbox'
				},
				items: [
					{
						xtype: 'container',
						layout: {
							type: 'hbox'
						},
						items: [
							{

								xtype: 'container',
								layout: {
									type: 'hbox'
								},
								items: [
									{
										xtype: 'button',
										reference: 'myButton',
										scale: 'portlet',
										iconCls: 'hdsm-dashboard-retail-forecasting-portlet-button-icon',
										ui: 'hdsm-dashboard-portlet-button',
										width: 130,
										height: 130,
										margin: '5',
										padding: '0',
										handler: 'onButtonClick'
									},
									{
										xtype: 'bcDisplayField',
										labelWidth: '100%',
										margin: '10 0 5 8',
										fieldLabel: BC.i18n.text.common.msg.noMatchDataFound.TEXT,
										bind: {
											hidden: '{!hideControls}'
										}
									}
								]
							},
							{

								xtype: 'container',
								layout: {
									type: 'vbox'
								},
								padding: '10 0 0 0',
								bind: {
									hidden: '{hideControls}'
								},
								items: [
									{
										xtype: 'bcKeyValueCombo',
										label: 'Choose Stichtag',
										valueField: 'idStichtag',
										displayField: 'stichtagText',
										//autoLoadOnValue: true,
										width: 290,
										editable: false,
										bind: {
											store: '{stichtageStore}',
											selection: '{combos.currentStichtage}',
											value: '{combos.currentStichtageId}'
										},
									},
									{
										xtype: 'bcKeyValueCombo',
										label: 'geoType',
										valueField: 'id',
										displayField: 'text',
										width: 290,
										editable: false,
										bind: {
											store: '{geoTypeStore}',
											selection: '{combos.currentGeoType}',
										},
									},
									{
										xtype: 'bcKeyValueCombo',
										label: 'Region',
										valueField: 'id',
										displayField: 'text',
										width: 290,
										editable: false,
										bind: {
											store: '{regionStore}',
											selection: '{combos.currentRegion}',
											hidden: '{combos.currentGeoType.id !== "REGION"}'
										},
									},
									{
										xtype: 'bcKeyValueCombo',
										label: 'District',
										valueField: 'id',
										displayField: 'text',
										width: 290,
										editable: false,
										bind: {
											store: '{distriktStore}',
											selection: '{combos.currentDistrict}',
											value: '{combos.currentDistrictId}',
											hidden: '{combos.currentGeoType.id !== "DISTRIKT"}'
										},
									},
								]
							},
						]
					},
					{

						xtype: 'container',
						maxHeight: 500,
						width: '100%',
						layout: {
							type: 'vbox'
						},
						bind: {
							hidden: '{hideControls}'
						},
						items: [
							{
								xtype: 'bcDisplayField',
								labelWidth: '100%',
								margin: '5 0 5 8',
								bind: {
									fieldLabel: '{nachLabelText}'
								}
							},
							{
								xtype: 'container',
								reference: 'sensitiveLink',
								width: '100%',
								margin: '5 0 10 8'
							},
							{

								xtype: 'container',
								width: '100%',
								height: 240,
								scrollable: 'vertical',
								layout: {
									type: 'vbox'
								},
								items: [
									{
										xtype: 'cartesian',
										reference: 'portletChart',
										width: '100%',
										//width: 430,
										flipXY: true,
										bind: {
											store: '{chartStore}',
											behavior: '{portletDataBehavior}',
											height: '{chartHeight}'
										},
										//downloadServerUrl: '//svg.sencha.io',
										animation: false,
										listeners: {
											render: 'onChartRender',
										},
										axes: [{
											type: 'numeric3d',
											position: 'bottom',
											fields: ['base', 'miss', 'over'],
											label: {
												font: '7px hyundaiTextRegular, arial, tahoma, helvetica',
												color: '#3c3947',
												//rotation: {degrees: 90}
											},
											grid: {
												odd: {
													fillStyle: 'rgba(255, 255, 255, 0.06)'
												},
												even: {
													fillStyle: 'rgba(0, 0, 0, 0.05)'
												}
											}
										}, {
											type: 'category3d',
											position: 'left',
											fields: HDSM.modelGen.retailforecast.PortletGraphBarItemOTOModel.metadata.title.name,
											style: {
												majorTickSize: 0,
												axisLine: false
											},
											label: {
												'text-anchor': 'right',
												fontSize: 11,
												color: '#3c3947',
											},
											grid: true,
										}, {
											linkedTo: 1,
											grid: false,

											style: {
												majorTickSize: 'number',
												axisLine: true
											},
											renderer: 'onIconRender',

										}],

										series: [{
											type: 'bar3d',
											xField: HDSM.modelGen.retailforecast.PortletGraphBarItemOTOModel.metadata.title.name,
											yField: ['base', 'miss', 'over'],
											colors: barColors,
											highlightCfg: {
												saturationFactor: 0
											},
											style: { minGapWidth: 2 },
											renderer: function (sprite, config, data, index) {
												const overValue = data.store.getAt(index).get('over'),
													missValue = data.store.getAt(index).get('miss'),
													currentColorIndex = barColors.indexOf(sprite.attr.fillStyle),
													lastNonzeroIndex =
														missValue === 0 && overValue === 0 ?
															0 : overValue === 0 ?
															1 : 2;

												return {
													fillStyle: barColors[Math.min(currentColorIndex, lastNonzeroIndex)]
												}
											},

											label: {
												field: ['base', 'miss', 'over'],
												display: 'outside',
												fontSize: '11px',

												renderer: function (value, sprite, config, data, index) {
													let result = {};
													const dataItem = data.store.getAt(index),
														forecastValue = dataItem.get('forecast'),
														zielValue = dataItem.get('ziel');


													const colorIndex = barColors.indexOf(config.calloutColor);
													if (colorIndex === barColors.length - 1) {
														result.text = '  ' + forecastValue + '/' + zielValue;
														//result.color = 'black';
														//result.display = forecastValue > 380 ? 'outside' : 'insideEnd';  //insideStart, insideEnd, outside
														result.display = 'outside';

														return result;
													} else {
														return { text: '  ', display: 'none' };
													}
												}
											},
											tooltip: {
												trackMouse: true,
												allowBlank: false,

												listeners: {
													beforeshow: function (toolTip/*, model, item*/) {
														return toolTip.html != null;
													}
												},
												renderer: function (toolTip, record/*, item*/) {
													/** @type HDSM.retailforecast.PortletGraphBarItemOTO */
													const data = record.getData();
													if (data.barTooltip == null) {
														toolTip.setHtml(null);
													} else {
														toolTip.setHtml(data.barTooltip);
													}
												}
											}
										}]
									}
								]
							}
						]
					}
				]
			},
		],
	}
});
