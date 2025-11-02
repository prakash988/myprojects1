/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 28.03.2019
 */
Ext.define('PSAFS.view.dashboard.CarBonusPortlet', {
	extend: 'PSAFS.component.dashboard.Portlet',
	alias: 'part.psafsCarBonusPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.car.CarBonusApplicationOverviewOTOModel',
		'PSAFS.view.carbonus.CustomerCarBonusBrowseTab',
		'PSAFS.view.dashboard.CarBonusPortletController',
		'PSAFS.view.dashboard.CarBonusPortletViewModel'
	],

	listeners: { 'render': 'onRender', 'refresh': 'onRefresh' },

	viewTemplate: {
		controller: 'psafsCarBonusPortletController',
		viewModel: {
			type: 'psafsCarBonusPortletViewModel'
		},

		getCarBonusDetailTabConfig: function () {
			return {
				xtype: 'psafsCustomerCarBonusBrowseTab'
			};
		},

		collapsible: false,

		title: PSAFS.i18n.text.contact.dashboard.title.MYCARBONUS,

		width: 420,
		height: 225,

		portletButtonConfig: {
			iconCls: 'psafs-dashboard-car-bonus-button',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0',
			handler: 'onButtonClick'
		},

		flex: 1,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		items: [
			{
				xtype: 'bcFormPanel',
				bindToRecord: 'carBonusPortletData',
				cls: 'padding-top-5',
				maxHeight: 158,
				defaults: {
					flex: 1,
					width: 270,
					xtype: 'bcDisplayField',
					cls: 'right-aligned-displayField',
					labelWidth: 180,
					style: {
						'padding-left': '20px'
					}
				},
				layout: {
					type: 'vbox',
					align: 'start',
					pack: 'start'
				},
				items: (function () {
					var metadata = PSAFS.modelGen.car.CarBonusApplicationOverviewOTOModel.metadata;

					return [
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.carBonus.field.label.DEALER,
							queryParam: 'searchPattern',
							isFormField: false,
							labelWidth: 65,
							editable: true,
							hideTrigger: true,
							defaultBindProperty: 'selection',
							name: 'handlerCombo',
							hidden: true,
							minChars: 3,
							style: {},
							bind: {
								store: '{dealerStore}',
								behavior: '{viewDealerPermissionBehavior}',
								selection: '{selectedDealer}'
							},
							listeners: {
								select: 'onDealerComboStoreSelection'
							}
						},
						{
							cls: 'right-aligned-displayField margin-top-5',
							fieldLabel: PSAFS.i18n.text.carBonus.field.label.CURRENTLYINCOMPLETE,
							metadata: metadata.incomplete,
							height: 7,
							renderer: 'linkRenderer',
							style: {
								'margin-top:': '-5px; !important'
							}
						},
						{
							cls: 'right-aligned-displayField margin-top-5',
							fieldLabel: PSAFS.i18n.text.carBonus.field.label.CURRENTLYFAULTY,
							metadata: metadata.faulty,
							height: 7,
							renderer: 'linkRenderer',
							style: {
								'margin-top:': '-5px;'
							}
						},
						{
							cls: 'right-aligned-displayField margin-top-5',
							fieldLabel: PSAFS.i18n.text.common.field.label.THEREOF + '*',
							height: 7,
							style: {
								'margin-top:': '-5px;'
							}
						},
						{
							cls: 'right-aligned-displayField margin-top-5',
							fieldLabel: PSAFS.i18n.text.carBonus.field.label.SALESDATEFAULTY,
							metadata: metadata.salesContractDateFault,
							height: 7,
							renderer: 'linkRenderer'
						},
						{
							cls: 'right-aligned-displayField margin-top-5',
							fieldLabel: PSAFS.i18n.text.carBonus.field.label.LCDVFAULTY,
							metadata: metadata.lcdvCodeFault,
							height: 7,
							renderer: 'linkRenderer'
						},
						{
							cls: 'right-aligned-displayField margin-top-5',
							fieldLabel: PSAFS.i18n.text.carBonus.field.label.USAGETYPEAULTY,
							metadata: metadata.customerContractUsageTypeFault,
							height: 7,
							renderer: 'linkRenderer'
						},
						{
							cls: 'right-aligned-displayField margin-top-5',
							fieldLabel: PSAFS.i18n.text.carBonus.field.label.BANKPROCTFAULTY,
							metadata: metadata.bankProductFault,
							height: 7,
							renderer: 'linkRenderer'
						}
					]
				})()
			}
		]
	}
});
