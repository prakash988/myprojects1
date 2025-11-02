/**
 * CustomerContractPortlet
 *
 * @author Sreeraj Rajappan
 * @since 29-03-2018
 */
Ext.define('PSAFS.view.dashboard.CustomerContractPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.psafsCustomerContractPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.AppUtils',
		'PSAFS.i18n',
		'PSAFS.view.dashboard.CustomerContractPortletController',
		'PSAFS.view.dashboard.CustomerContractPortletViewModel'
	],

	uses: [
		'PSAFS.view.contract.ContractBrowseTab'
	],

	viewTemplate: {

		controller: 'psafsCustomerContractPortletController',
		viewModel: {
			type: 'psafsCustomerContractPortletViewModel'
		},

		getContractBrowseTabConfig: function () {
			return {
				xtype: 'psafsContractBrowseTab'
			};
		},

		listeners: {
			refresh: 'onRefresh'
		},

		layout: {
			type: 'hbox',
			align: 'center'
		},

		collapsible: false,

		title: PSAFS.i18n.keys.customer.contract.dashboard.field.label.CUSTOMERCONTRACT.getText(PSAFS.AppUtils.mandantLocale(BC.User.mandantContext)),

		width: 420,
		height: 225,

		portletButtonConfig: {
			iconCls: 'psafs-dashboard-customer-contract-portlet-button',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0',
			handler: 'onButtonClick'
		},

		items: [
			{
				xtype: 'bcFormPanel',
				flex: 1,
				height: 190,
				layout: {
					type: 'vbox',
					align: 'top'
				},
				items: (function () {
					return [
						{
							xtype: 'container',
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							width: '100%',
							padding: '0',
							items: [
								{
									xtype: 'bcKeyValueCombo',
									queryMode: 'local',
									editable: true,
									height: 24,
									width: 80,
									reference: 'responsibleUserRoleCombo',
									hidden: true,
									bind: {
										store: '{userRoleStore}',
										hidden: '{responsibleUserRoleComboHidden}'
									},
									listeners: {
										select: 'onResponsibleUserRoleSelect'
									}
								},
								{
									xtype: 'bcKeyValueCombo',
									editable: true,
									hideTrigger: true,
									allowBlank: false,
									minChars: 3,
									flex: 1,
									height: 24,
									queryParam: 'query',
									reference: 'salesAreaResponsibleUserCombo',
									margin: '0 0 0 8',
									hidden: true,
									bind: {
										store: '{responsibleUserStore}',
										hidden: '{responsibleUserComboHidden}'
									},
									listeners: {
										select: 'onSalesAreaResponsibleUserSelect',
										expand: function(){
											this.getStore().reload();
										}
									}
								}
							]
						},
						{
							xtype: 'fieldcontainer',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							margin: '10 0 0 0',
							defaults: {
								xtype: 'bcDisplayField',
								labelStyle: 'text-align: left;',
								margin: 0,
								padding: 0,
								width: 270,
								labelWidth: 200,
								style: {
									textAlign: 'right',
									margin: '0'
								}
							},
							items: [
								{
									reference: 'customerContractsInProgress',
									margin: '0 0 8 0',
									hidden: true,
									bind: {
										hidden: '{customerContractsInProgressHidden}'
									}
								},
								{
									xtype: 'box',
									style: {
										textAlign: 'left'
									},
									html: PSAFS.i18n.text.customer.contract.dashboard.field.label.CONTRACTSISOPENAND
								},
								{
									reference: 'expiredCustomerContracts',
									height: 18,
									hidden: true
								},
								{
									reference: 'customerContractsExpireIn30Days',
									height: 18,
									hidden: true
								},
								{
									reference: 'appliedCustomerContracts',
									hidden: true,
									height: 18,
									margin: '8 0 0 0'
								},
								{
									reference: 'releasedCustomerContracts',
									height: 18,
									hidden: true
								},
								{
									reference: 'activeCustomerContracts',
									height: 20,
									hidden: true
								},
								{
									xtype: 'container',
									height: 1,
									behavior: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
									margin: '4 0 4 0',
									style: 'background-color: #B5B8C8;',
									hidden: true,
									bind: {
										hidden: '{separatorHidden}'
									}
								},
								{
									reference: 'currentCustomerContractsInProgress',
									cls: 'margin-top-2',
									hidden: true,
									padding: '10 0 0 0',
									height: 18
								}
							]
						}
					]
				})()
			}
		]
	}
});