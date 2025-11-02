/**
 * View for MeineAnfragenPortlet
 *
 * @author solan
 * @since 30-Oct-19
 */

Ext.define('HDSM.view.dashboard.MeineAnfragenPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.hdsmMeineAnfragenPortlet',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.i18n',
		'Ext.layout.container.VBox',
		'Ext.layout.container.HBox',
		'HDSM.i18n',
		'HDSM.view.dashboard.MeineAnfragenPortletController',
		'HDSM.view.dashboard.MeineAnfragenPortletViewModel',
	],

	uses: [
		'HDSM.view.anfrage.browse.AnfrageBrowseTab'
	],

	viewTemplate: {
		controller: 'hdsmMeineAnfragenPortletController',
		viewModel: {
			type: 'hdsmMeineAnfragenPortletViewModel'
		},

		getMeineAnfragenBrowseTabConfig: function () {
			return {
				xtype: 'hdsmAnfrageBrowseTab'
			};
		},

		collapsible: true,
		resizingTools: true,

		autoHeight: true,
		width: 450,
		minHeight: 500,
		maxHeight: 700,

		title: BC.i18n.Localizator.createKey("HDSM.i18n", "$$dashboard.MeineAnfragenPortlet|Meine Anfragen##"),

		items: [{
			xtype: 'container',
			reference: 'meineAnfragenPortletDataArea',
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
						iconCls: 'hdsm-dashboard-meine-anfragen-portlet-button-icon',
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
								defaults: {
									cls: 'label-combobox',
									width: 290,
									defaultBindProperty: null,
									editable: false,
								},
								items: [
									{
										xtype: 'bcComboBox',
										fieldLabel: HDSM.i18n.text.common.menu.label.ROLLE,
										queryMode: 'local',
										valueField: 'id',
										forceSelection: true,
										bind: {
											store: '{cOptionPortletStore}',
											value: '{cOption}',
											behavior: '{cOptionBehavior}'
										},
										listeners: {
											select: 'selectCOption'
										}
									}, {
										xtype: 'bcComboBox',
										fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$Region##"),
										displayField: 'name',
										valueField: 'idRegion',
										queryMode: 'local',
										forceSelection: false,
										bind: {
											store: '{dOptionPortletStore}',
											value: '{dOption}',
											behavior: '{meineAnfragenRegionBehavior}'
										},
										listeners: {
											select: 'selectDOption'
										}
									}, {
										xtype: 'bcComboBox',
										fieldLabel: BC.i18n.Localizator.createKey("HDSM.i18n", "$$District##"),
										displayField: 'code',
										valueField: 'idDistrikt',
										queryMode: 'local',
										forceSelection: false,
										bind: {
											store: '{dOptionPortletStore}',
											value: '{dOption}',
											behavior: '{meineAnfragenDistrikteBehavior}'
										},
										listeners: {
											select: 'selectDOption'
										}
									}
								]
							},
							// {
							// 	xtype: 'container',
							// 	reference: 'zumMeineAnfragen',
							// 	width: 180,
							// 	margin: '5 0 10 0'
							// }
						]
					},

				]

			}, {

				xtype: 'container',
				layout: {
					type: 'vbox'
				},
				items: {
					reference: 'meineAnfragenPortletDataContainer',
					listeners: {
						addItemsToContainer: (data, container) => {
							Ext.suspendLayouts();
							const meineAnfragenData = data;
							container.removeAll();
							const getMeineAnfragenLink = (item) => (
								{
									xtype: 'bcDisplayField',
									style: {
										textAlign: 'right'
									},
									excludeForm: true,
									value: item,
									width: 70,
									renderer: 'meineAnfragenLinksRenderer'
								}
							);
							meineAnfragenData.forEach(item => {
								if (item.mainRow) {
									container.add({
										xtype: 'container',
										margin: '5 0 5 10',
										height: 20,
										layout: {
											type: 'hbox'
										},
										items: [{
											xtype: 'bcDisplayField',
											excludeForm: true,
											value: item.label,
											width: 355
										},
											getMeineAnfragenLink(item)
										]
									})
								} else {
									container.add({
										xtype: 'container',
										margin: '0 0 0 25',
										height: 20,
										layout: {
											type: 'hbox'
										},
										items: [{
											xtype: 'bcDisplayField',
											excludeForm: true,
											value: item.label,
											width: 340
										},
											getMeineAnfragenLink(item)
										]
									})
								}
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
