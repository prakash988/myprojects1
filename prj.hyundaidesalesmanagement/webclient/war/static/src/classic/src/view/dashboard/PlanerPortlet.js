/**
 * Planer Portlet
 *
 * @author Ladislav Solana
 * @since 18-Feb-19
 */
Ext.define('HDSM.view.dashboard.PlanerPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.hdsmPlanerPortlet',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.i18n',
		'BC.modelGen.MessageOTOModel',
		'Ext.layout.container.VBox',
		'Ext.layout.container.HBox',
		'Ext.chart.CartesianChart',
		'Ext.chart.axis.Numeric3D',
		'Ext.chart.axis.Category3D',
		'Ext.chart.series.Bar3D',
		// Need for chart VerticalGrid3D, HorizontalGrid3D and ItemHighlight
		'Ext.chart.grid.VerticalGrid3D',
		'Ext.chart.grid.HorizontalGrid3D',
		'Ext.chart.interactions.ItemHighlight',
		'Ext.form.Label',
		'HDSM.i18n',
		'HDSM.modelGen.planer.PlanerPortletModellSetDetailOTOModel',
		'HDSM.view.dashboard.PlanerPortletController',
		'HDSM.view.dashboard.PlanerPortletViewModel'
	],

	viewTemplate: {

		title: HDSM.i18n.text.text.dashboard.field.label.LAGERWAGEN_PLANER,

		controller: 'hdsmPlanerPortletController',
		viewModel: {
			type: 'hdsmPlanerPortletViewModel'
		},

		getPlanerBrowseTabConfig: function () {
			// value is returned in descendant
			return null;
		},

		getPlanerDetailTabConfig: function () {
			// value is returned in descendant
			return null;
		},

		listeners: {
			refresh: 'onRefresh'
		},

		collapsible: true,
		resizingTools: true,

		autoHeight: true,
		width: 450,
		minHeight: 600,
		maxHeight: 800,

		items: [
			{
				xtype: 'container',
				reference: 'portletDataArea',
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
								xtype: 'button',
								reference: 'myButton',
								scale: 'portlet',
								bind: {
									iconCls: '{portletIconCls}'
								},
								ui: 'hdsm-dashboard-portlet-button',
								width: 130,
								height: 130,
								margin: '5',
								padding: '0',
								handler: 'onButtonClick'
							},
							{
								xtype: 'bcFormPanel',
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								width: 310,
								items: [
									{
										height: 50,
										layout: {
											type: 'hbox',
										},
										items: [

											{
												xtype: 'bcKeyValueCombo',
												reference: 'hdlCombo',
												fieldLabel: null,
												emptyText: HDSM.i18n.text.NACH_HDL_NR__NAME_ODER_ORT_SUCHEN,
												width: 290,
												minChars: 3,
												queryParam: 'stringHaendler',
												bind: {
													store: '{haendlerAkteStore}',
													behavior: '{haendlerComboBoxBehavior}'
												},
												listConfig: {
													minWidth: 200,
													emptyText: BC.i18n.text.common.msg.noMatchDataFound.TEXT
												},
												hideTrigger: true,
												loadingText: BC.i18n.text.common.msg.wait.TEXT,
												forceSelection: true,
												displayTpl: '{haendlerDisplayTpl}',
												tpl: '{haendlerListTpl}',
												listeners: {
													select: 'onSelectRecord',
												}
											}
										]
									},
									{
										xtype: 'container',
										reference: 'zuDenDetails',
										width: 180,
										margin: '5 0 25 0',
										bind: {
											behavior: '{zuDenDetailsBehavior}'
										}
									},
									{
										xtype: 'bcDisplayField',
										style: null,
										renderer: (value) => {
											return ` <div style="font-size: 18px; color: #3c3947; font-weight: normal; font-family: hyundaiTextRegular arial tahoma helvetica,serif">${value}</div>`;
										},
										bind: {
											value: '{cartesianCaptions}',
											behavior: '{zuDenDetailsBehavior}'
										}
									}
								]
							},
						]
					},
					{
						xtype: 'cartesian',
						reference: 'portletChart',
						height: 400,
						width: 440,
						flipXY: true,
						bind: {
							store: '{modelSetStore}',
							behavior: '{portletDataBehavior}'
						},
						downloadServerUrl: '//svg.sencha.io',
						animation: false,
						listeners: {
							render: 'onChartRender',
						},
						axes: [{
							type: 'numeric3d',
							position: 'bottom',
							fields: HDSM.modelGen.planer.PlanerPortletModellSetDetailOTOModel.metadata.count.name,
							label: {
								font: '11px hyundaiTextRegular, arial, tahoma, helvetica',
								color: '#3c3947'
							},
							renderer: function (label, layout, lastLabel) {
								const layoutStr = layout.toString();
								// display only integers, decimals are replaced by ' '
								if (layoutStr.indexOf('.') === -1) {
									return layout;
								} else {
									return ' '
								}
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
							fields: HDSM.modelGen.planer.PlanerPortletModellSetDetailOTOModel.metadata.modellSetName.name,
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
							renderer: 'onCategoryRender'
						}, {
							linkedTo: 1,
							grid: false,
							label: {
								color: 'red',
								fontFamily: 'FontAwesome'
							},
							style: {
								majorTickSize: 'number',
								axisLine: true
							},
							renderIcons: true // used in renderer
						}],
						series: [{
							type: 'bar3d',
							xField: HDSM.modelGen.planer.PlanerPortletModellSetDetailOTOModel.metadata.modellSetName.name,
							yField: HDSM.modelGen.planer.PlanerPortletModellSetDetailOTOModel.metadata.count.name,
							highlightCfg: {
								saturationFactor: 0
							},
							style: {
								minGapWidth: 2
							},
							label: {
								fontWeight: 'bold',
								fontFamily: 'FontAwesome',
								field: HDSM.modelGen.planer.PlanerPortletModellSetDetailOTOModel.metadata.count.name,
								display: 'outside',
								renderer: function (text, sprite, config, data, index) {
									let result = {};
									const dataItem = data.store.getAt(index);
									const metadata = HDSM.modelGen.planer.PlanerPortletModellSetDetailOTOModel.metadata;
									const countValue = dataItem.get(metadata.count.name);
									const shortWarningMessageAboutCarsToBeReplaced = dataItem.get(metadata.shortWarningMessageAboutCarsToBeReplaced.name);

									result.text = countValue;
									result.color = 'black';
									if (shortWarningMessageAboutCarsToBeReplaced) {
										result.text = `${result.text}  (` + shortWarningMessageAboutCarsToBeReplaced + ')';
										result.color = 'red';
									}

									return result;
								}
							},
							renderer: function (sprite, config, data, index) {
								const dataItem = data.store.getAt(index);
								const metadata = HDSM.modelGen.planer.PlanerPortletModellSetDetailOTOModel.metadata;
								const countValue = dataItem.getData(metadata.count.name);
								const shortWarningMessageAboutCarsToBeReplaced = dataItem.get(metadata.shortWarningMessageAboutCarsToBeReplaced.name);
								let resultRendering;
								if (shortWarningMessageAboutCarsToBeReplaced) {
									resultRendering = {
										fillStyle: '#888888'
									};
								} else if (countValue.count < 0) {
									resultRendering = {
										fillStyle: '#FF0000'
									};
								} else if (countValue.count === 0) {
									resultRendering = {
										fillStyle: '#FFA500'
									};
								} else if (countValue.count > 0) {
									resultRendering = {
										fillStyle: '#008000'
									};
								}
								return resultRendering;
							},
							tooltip: {
								trackMouse: true,
								listeners: {
									beforeshow: function (toolTip) {
										return toolTip.html !== undefined && toolTip.html !== null;
									}
								},
								renderer: function (toolTip, record, item) {
									let returnHtml = '',
										/** @type HDSM.planer.PlanerPortletModellSetDetailOTO */
										itemData = item.record.getData();

									if (itemData.carsToBeReplacedList.length > 0) {
										for (let i = 0; i < itemData.carsToBeReplacedList.length; i++) {
											returnHtml += itemData.carsToBeReplacedList[i].warningMessage + '</br>';
										}
										toolTip.setHtml(returnHtml);
									} else {
										toolTip.setHtml(null);
									}
								}
							}
						}]
					},
					{
						xtype: 'label',
						margin: '5 10 10 10',
						width: '100%',
						bind: {
							behavior: '{portletDataMessageBehavior}',
							text: '{portletDataMessage}',
						}
					}
				]
			},
		]
	},
	displayForm: function (instance, currentConfig, callback, scope) {
		callback.call(scope || this, {
			haendlerDisplayTpl: Ext.create('Ext.XTemplate', '<tpl for=".">{haendlerNummer} / {haendlerName} / {ort}</tpl>'),
			haendlerListTpl: Ext.create('Ext.XTemplate',
				'<ul class="x-list-plain"><tpl for=".">',
				'<li role="option"  class="x-boundlist-item portlet-toolTip">' +
				'<span data-qtip="{haendlerNummer} / {haendlerName} / {ort}">{haendlerNummer} / {haendlerName} / {ort}</span>' +
				'</li>',
				'</tpl></ul>'
			)
		});
	}
});
