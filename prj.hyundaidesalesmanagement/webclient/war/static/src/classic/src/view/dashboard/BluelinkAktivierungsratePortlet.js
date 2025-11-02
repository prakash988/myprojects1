/**
 * Bluelink Aktivierungsrate Portlet
 *
 * @author mariia.myhulia
 * @since 14.07.2023
 */
Ext.define('HDSM.view.dashboard.BluelinkAktivierungsratePortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.hdsmBluelinkAktivierungsratePortlet',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.GridPanel',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletTableRowOTOModel',
		'HDSM.view.dashboard.BluelinkAktivierungsratePortletController',
		'HDSM.view.dashboard.BluelinkAktivierungsratePortletViewModel'
	],


	viewTemplate: {
		controller: 'hdsmBluelinkAktivierungsratePortletController',
		viewModel: {
			type: 'hdsmBluelinkAktivierungsratePortletViewModel'
		},

		getBluelinkAktivierungsrateTabConfig: function () {
			return {
				xtype: 'hdsmBluelinkAktivierungsrate'
			};
		},

		collapsible: true,
		resizingTools: true,

		autoHeight: true,
		width: 450,
		minHeight: 500,
		maxHeight: 700,

		title: HDSM.i18n.text.common.menu.label.BLUELINK_AKTIVIERUNGSRATE,

		items: [{
			xtype: 'container',
			reference: 'BluelinkAktivierungsratePortletDataArea',
			layout: {
				type: 'vbox'
			},
			items: [{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				items: [{
					xtype: 'button',
					reference: 'myButton',
					scale: 'portlet',
					iconCls: 'hdsm-dashboard-blue-link-portlet-button-icon',
					ui: 'hdsm-dashboard-portlet-button',
					width: 130,
					height: 130,
					margin: '5',
					padding: '0',
					handler: 'onButtonClick'
				}, {
					xtype: 'bcFormPanel',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					width: 310,
					items: [{
						height: 140,
						layout: {
							type: 'vbox',
						},
						items: [{
							xtype: 'bcComboBox',
							width: 290,
							defaultBindProperty: null,
							queryMode: 'local',
							valueField: 'id',
							forceSelection: true,
							editable: false,
							margin: '0 0 2 0',
							bind: {
								store: '{cOptionPortletStore}',
								value: '{cOption}',
								behavior: '{cOptionBehavior}'
							},
							listeners: {
								select: 'selectCOption'
							}
						}, {
							xtype: 'bcKeyValueCombo',
							reference: 'hdlCombo',
							margin: '0 0 2 0',
							fieldLabel: null,
							width: 290,
							minChars: 3,
							queryParam: 'stringHaendler',
							emptyText: HDSM.i18n.text.NACH_HDL_NR__NAME_ODER_ORT_SUCHEN,
							bind: {
								store: '{dOptionSearchPortletStore}',
								behavior: '{hdlComboSearchingTextAreaBehavior}',
								value: '{autoCompleteComboValue}'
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
						}, {
							xtype: 'bcComboBox',
							margin: '0 0 2 0',
							width: 290,
							defaultBindProperty: null,
							displayField: 'name',
							valueField: 'idRegion',
							queryMode: 'local',
							forceSelection: false,
							editable: false,
							bind: {
								store: '{dOptionPortletStore}',
								value: '{dOption}',
								behavior: '{regionBehavior}'
							},
							listeners: {
								select: 'changeOption'
							}
						}, {
							xtype: 'bcComboBox',
							margin: '0 0 2 0',
							width: 290,
							defaultBindProperty: null,
							displayField: 'code',
							valueField: 'idDistrikt',
							queryMode: 'local',
							forceSelection: false,
							editable: false,
							bind: {
								store: '{dOptionPortletStore}',
								value: '{dOption}',
								behavior: '{distrikteBehavior}'
							},
							listeners: {
								select: 'changeOption'
							}
						}, {
							xtype: 'bcLocalizedEnumCombo',
							margin: '0 0 2 0',
							enumName: HDSM.EnumMetadata.bluelinkaktivierungsrate.ShowDelivered.systemName,
							defaultBindProperty: 'selection',
							width: 290,
							editable: false,
							forceSelection: false,
							bind: {
								value: '{showDelivered}',
								selection: '{showDeliveredSelection}',
								behavior: '{nonDOptionBehavior}'
							},
							listeners: {
								select: 'changeOptionForNonDOption'
							}
						}, {
							xtype: 'container',
							width: 290,
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							items: [{
								xtype: 'bcComboBox',
								defaultBindProperty: null,
								displayField: 'text',
								valueField: 'value',
								queryMode: 'local',
								forceSelection: false,
								flex: 1,
								editable: false,
								bind: {
									store: '{selectedDateStore}',
									value: '{selectedDate}',
									behavior: '{nonDOptionBehavior}'
								},
								listeners: {
									select: 'changeOptionForNonDOption'
								}
							}, {
								xtype: 'container',
								reference: 'zumBluelinkAktivierungsrate',
								flex: 1,
								margin: '6 0 5 10'
							}]
						}]
					}]
				}]

			}, {
				xtype: 'container',
				items: [{
					xtype: 'bcGridPanel',
					width: 445,
					bind: {
						store: '{tableDataStore}',
						behavior: '{portletContentBehavior}'
					},
					enableColumnMove: false,
					disableSelection: true,
					viewConfig: {
						overItemCls: '',
						listeners: {
							refresh: function (view) {
								view.getNodes().forEach(function (row) {
									let record = view.getRecord(row);
									if (record.get(HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletTableRowOTOModel.metadata.bold.name)) {
										row.style.fontWeight = 'bold';
									} else if (record.get(HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletTableRowOTOModel.metadata.isTransparent.name)) {
										row.style.backgroundColor = 'transparent';
										row.style.borderBottom = 'none';
									}
								});
							}
						}
					},
					columns: function () {
						const metaData = HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsratePortletTableRowOTOModel.metadata;
						const getCol = function (config) {
							config.sortable = config.resizable = config.hideable = false;
							config.align = config.align || 'center';
							return BC.utils.ClassicGridUtils.getColumnByType(config);
						};
						return [
							getCol({
								width: 150,
								align: 'left',
								metadata: metaData.rowName
							}),
							getCol({
								text: HDSM.i18n.text.view.dashboard.BluelinkAktivierungsratePortlet.STUFE1,
								flex: 1,
								metadata: metaData.stufe1,
								renderer: 'linkRenderer'
							}),
							getCol({
								text: HDSM.i18n.text.view.dashboard.BluelinkAktivierungsratePortlet.STUFE2,
								flex: 1,
								metadata: metaData.stufe2,
								renderer: 'linkRenderer'
							})
						]
					},
				}]
			}, {
				xtype: 'container',
				layout: {
					type: 'vbox'
				},
				bind: {
					behavior: '{portletContentBehavior}'
				},
				items: [{
					xtype: 'bcDisplayField',
					value: HDSM.i18n.text.view.dashboard.BluelinkAktivierungsratePortlet.DERZEIT_NOCH_OFFENE_AKTIVIERUNGEN,
					margin: '0 0 0 10',
					padding: '0',
				}, {
					width: 430,
					tpl: '{linksTpl}',
					bind: {
						data: '{linksTplData}'
					}
				}]
			}]
		}]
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
			),
			linksTpl: Ext.create('Ext.XTemplate',
				'<ul style="margin: 0!important;"><tpl for=".">',
				'<li>' +
				'<span>{.}</span>' +
				'</li>',
				'</tpl></ul>'
			),
		});
	}
});
