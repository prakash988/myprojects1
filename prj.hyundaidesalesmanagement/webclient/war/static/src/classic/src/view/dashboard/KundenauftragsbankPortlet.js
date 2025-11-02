/**
 * View for MeineFzgPortlet
 *
 * @author solan
 * @since 30-Oct-19
 */

Ext.define('HDSM.view.dashboard.KundenauftragsbankPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.hdsmKundenauftragsbankPortlet',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.i18n',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.i18n',
		'HDSM.view.dashboard.KundenauftragsbankPortletController',
		'HDSM.view.dashboard.KundenauftragsbankPortletViewModel'
	],

	uses: [
		'HDSM.view.kundenauftragsbank.Kundenauftragsbank'
	],

	viewTemplate: {
		controller: 'hdsmKundenauftragsbankPortletController',
		viewModel: {
			type: 'hdsmKundenauftragsbankPortletViewModel'
		},

		getKundenauftragsbankTabConfig: function () {
			return {
				xtype: 'hdsmKundenauftragsbank'
			};
		},

		collapsible: true,
		resizingTools: true,

		autoHeight: true,
		width: 450,
		minHeight: 500,
		maxHeight: 700,

		title: HDSM.i18n.text.DASHBOARD_KUNDENAUFTRAGSBANKPORTLET_KUNDENAUFTRAGSBANK,

		items: [{
			xtype: 'container',
			reference: 'KundenauftragsbankPortletDataArea',
			layout: {
				type: 'vbox'
			},
			items: [{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				items: [
					{
						xtype: 'button',
						reference: 'myButton',
						scale: 'portlet',
						iconCls: 'hdsm-dashboard-kundenauftragsbank-portlet-button-icon',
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
								height: 100,
								layout: {
									type: 'vbox',
								},
								items: [
									{
										xtype: 'bcComboBox',
										width: 290,
										defaultBindProperty: null,
										queryMode: 'local',
										valueField: 'id',
										forceSelection: true,
										editable: false,
										bind: {
											store: '{cOptionPortletStore}',
											value: '{cOption}',
											behavior: '{cOptionBehavior}'
										},
										listeners: {
											select: 'selectCOption'
										}
									},
									{
										xtype: 'bcKeyValueCombo',
										reference: 'hdlCombo',
										fieldLabel: null,
										width: 290,
										minChars: 3,
										queryParam: 'stringHaendler',
										bind: {
											store: '{dOptionSearchPortletStore}',
											behavior: '{meineFzgSearchingTextAreaBehavior}',
											emptyText: '{meineFzgSearchingTextAreaEmptyTextFormula}',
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
									},
									{
										xtype: 'bcComboBox',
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
											behavior: '{meineFzgRegionBehavior}'
										},
										listeners: {
											select: 'selectDOption'
										}
									}, {
										xtype: 'bcComboBox',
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
											behavior: '{meineFzgDistrikteBehavior}'
										},
										listeners: {
											select: 'selectDOption'
										}
									}
								]
							},
							{
								xtype: 'container',
								reference: 'zumKundenauftragsbank',
								width: 180,
								margin: '5 0 10 0'
							}
						]
					},

				]

			}, {

				xtype: 'container',
				layout: {
					type: 'vbox'
				},
				items: {
					reference: 'meineFzgPortletDataContainer',
					listeners: {
						addItemsToContainer: (data, container) => {
							Ext.suspendLayouts();
							const meineFzgData = data;
							container.removeAll();
							const getMeineFzgLink = (item, isBold) => (
								{
									xtype: 'bcDisplayField',
									style: {
										textAlign: 'right'
									},
									fieldStyle: isBold ? 'font-weight: bold;' : undefined,
									excludeForm: true,
									value: item.value,
									width: 70,
									renderer: 'valueRenderer'
								}
							);
							meineFzgData.forEach(item => {
								const isBold = item.bold,
									isSeparator = item.addLineAfter;

								container.add({
									xtype: 'container',
									margin: '5 0 ' + (isSeparator ? '8px' : '0') + ' 10',
									height: isSeparator ? 23 : 20,
									style: isSeparator ? 'border-bottom: solid 1px black' : undefined,
									layout: 'hbox',
									items: [{
										xtype: 'bcDisplayField',
										excludeForm: true,
										value: item.label,
										fieldStyle: isBold ? 'font-weight: bold;' : undefined,
										width: 355
									},
										getMeineFzgLink(item, isBold)
									]
								});
							});
							Ext.resumeLayouts();
						}
					}
				}
			}]
		}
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

})
;
