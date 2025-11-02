/**
 * DealerDetailTab
 *
 * @author Sreeraj Rajappan
 * @since 07-12-2017
 */
Ext.define('PSAFS.view.dealer.DealerDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsDealerDetailTab',

	requires: [
		'BC.component.form.BooleanIconDisplayField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.plugin.RefreshManagerPlugin',
		'BC.view.tab.SlaveTabPanel',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.OtherMandantDataLinkButton',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerDetailOTOModel',
		'PSAFS.view.dealer.DealerDetailTabController',
		'PSAFS.view.dealer.DealerDetailTabViewModel',
		'PSAFS.view.dealer.care.DealerCareSubTab',
		'PSAFS.view.dealer.contact.DealerContactBrowseSubTab',
		'PSAFS.view.dealer.contact.DealerContactPersonSubTab',
		'PSAFS.view.dealer.document.DealerDocumentSubTab'
	],

	uses: [
		'PSAFS.view.dealer.GMapDialog'
	],

	controller: /* */  'psafsDealerDetailTabController',
	viewModel: { type: 'psafsDealerDetailTabViewModel' },

	title: PSAFS.i18n.text.common.title.DEALER,
	modeHolder: true,
	bind: {
		title: '{tabTitle}'
	},

	getDealerDetailsTabConfig: function () {
		return {
			xtype: 'psafsDealerDetailTab'
		};
	},

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	lazyItems: [{
		xtype: 'psafsGMapDialog',
		lazyConfigName: 'gMapDialog'
	}],

	bbar: [
		'->',
		{
			xtype: 'psafsOtherMandantDataLinkButton',
			text: PSAFS.i18n.text.dealer.field.label.LINKTODEALER,
			highlight: true,
			linkTarget: 'DEALER',
			hidden: true,
			bind: {
				otherMandantDataLink: '{linkedMandantDealer0}'
			}
		},
		{
			xtype: 'psafsOtherMandantDataLinkButton',
			text: PSAFS.i18n.text.dealer.field.label.LINKTODEALER,
			highlight: true,
			linkTarget: 'DEALER',
			hidden: true,
			bind: {
				otherMandantDataLink: '{linkedMandantDealer1}'
			}
		}
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'dealerRecord',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			scrollable: true,
			width: 1279,
			height: 116,
			defaults: {
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				minWidth: 220,
				defaults: {
					xtype: 'bcDisplayField',
					minWidth: 220,
					labelWidth: 80,
					labelStyle: 'line-height: 14px;',
					height: 10
				},
				flex: 1
			},
			items: [
				{
					minWidth: 250,
					items: [
						{
							fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALERNAME,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.dealerName,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALERNUMBER,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.dealerNumber
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.phone
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.FAX,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.fax
						}
					]
				},
				{
					defaults: {
						xtype: 'bcDisplayField',
						minWidth: 220,
						labelWidth: 60,
						labelStyle: 'line-height: 14px;',
						height: 10
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.STREET,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.streetAndNumber
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.CITY,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.city
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.ZIP,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.zip
						}
					]
				},
				{
					defaults: {
						xtype: 'bcDisplayField',
						minWidth: 220,
						labelWidth: 100,
						labelStyle: 'line-height: 14px;',
						height: 10
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.KAMSALESAREA,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.kamSalesAreaName,
							labelWidth: 110
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.DEALERSALESAREA,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.salesAreaName,
							labelWidth: 110
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.responsibleSalesAreaKamUserName,
							labelWidth: 110
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.B2B_USER,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.responsibleSalesAreaB2bUserName,
							labelWidth: 110,
							tooltip: true
						}
					]
				},
				{
					items: [
						{
							xtype: 'bcBooleanIconDisplayField',
							trueCls: 'icon-boolean-column-checked icon-left',
							falseCls: 'icon-boolean-column-unchecked icon-left',
							fieldLabel: PSAFS.i18n.text.dealer.field.label.ACTIVE,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.active
						},
						{
							fieldLabel: PSAFS.i18n.text.dealer.field.label.USERCARDEALERTYPENAME,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.usedCarDealerTypeName,
							bind: {
								behavior: '{usedCarDealerTypeBehavior}'
							}
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.email,
							tooltip: true
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.WWW,
							metadata: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.www,
							tooltip: true
						}
					]
				},
				{
					layout: {
						type: 'vbox',
						align: 'center',
						pack: 'center'
					},
					minWidth: 150,
					items: [
						PSAFS.component.Button.createButtonEdit({
							text: PSAFS.i18n.text.dealer.button.text.MAP,
							iconCls: '',
							height: 32,
							minWidth: 100,
							maxWidth: 100,
							highlight: true,
							handler: 'onShowMapBtnClick'
						})
					]
				}
			]
		}, //header end,
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'dealerSlaveTabPanel',
			modalTabModification: true,
			flex: 1,
			height: 300,
			plugins: [{
				ptype: 'bcRefreshManagerPlugin',
				xtypeDependencyMap: true,
				eventDependencyMap: {
					refresh: 'refresh',
					datachanged: 'refresh'
				}
			}],
			tabItems: [
				{
					xtype: 'psafsDealerContactBrowseSubTab',
					tabPermissionName: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.viewDealerContactListPermissionLevel.name,
					listeners: {
						datachanged: 'onDealerSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsDealerContactPersonSubTab',
					tabPermissionName: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.viewDealerPersonListPermissionLevel.name,
					listeners: {
						datachanged: 'onDealerSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsDealerDocumentSubTab',
					tabPermissionName: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.viewDealerDocumentListPermissionLevel.name,
					listeners: {
						datachanged: 'onDealerSlaveTabDataChanged'
					}
				},
				{
					xtype: 'psafsDealerCareSubTab',
					tabPermissionName: PSAFS.modelGen.dealer.DealerDetailOTOModel.metadata.viewDealerCareDataPermissionLevel.name,
					listeners: {
						datachanged: 'onDealerSlaveTabDataChanged'
					}
				}
			],
			bind: {
				tabPermissions: '{dealerRecord}'
			}
		}
	]
});
