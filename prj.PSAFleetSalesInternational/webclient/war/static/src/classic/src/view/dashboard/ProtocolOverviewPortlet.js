/**
 * Protocol overview portlet
 *
 * @author bretislav.kindl
 * @since 25.02.2021
 */
Ext.define('PSAFS.view.dashboard.ProtocolOverviewPortlet', {
	extend: 'PSAFS.component.dashboard.Portlet',
	alias: 'part.psafsProtocolOverviewPortlet',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.i18n',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'PSAFS.i18n',
		'PSAFS.view.dashboard.ProtocolOverviewPortletController',
		'PSAFS.view.dashboard.ProtocolOverviewPortletViewModel'
	],


	viewTemplate: {

		controller: 'psafsProtocolOverviewPortletController',
		viewModel: {
			type: 'psafsProtocolOverviewPortletViewModel'
		},

		listeners: {
			refresh: 'onRefresh'
		},

		layout: {
			type: 'hbox'
		},

		collapsible: false,

		title: PSAFS.i18n.text.dashboard.protocolOverviewPortlet.TITLE,

		width: 420,
		height: 250,

		portletButtonConfig: {
			iconCls: 'psafs-dashboard-contract-button',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0',
			handler: 'onButtonClick'
		},

		items: [
			{
				//xtype: 'bcFormPanel',
				xtype: 'container',
				width: 286,
				//height: 186,
				padding: '10 0',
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
							width: '98%',
							items: [
								{
									xtype: 'bcLocalizedEnumCombo',
									editable: false,
									height: 24,
									width: 120,
									reference: 'ownerTypeCombo',
									bind: {
										behavior: '{customerCareUserRoleFilterBehaviour}',
										store: '{ownerTypeStore}'
									},
									listeners: {
										select: 'onOwnerTypeSelect'
									}
								},
								{
									xtype: 'bcKeyValueCombo',
									editable: true,
									hideTrigger: true,
									minChars: 3,
									flex: 1,
									height: 24,
									queryParam: 'query',
									reference: 'protocolOverviewUserCombo',
									margin: '0 0 0 8',
									bind: {
										behavior: '{customerCareUserRoleFilterBehaviour}',
										store: '{protocolOverviewUsersStore}'
									},
									listeners: {
										select: 'onOwnerSelect',
										expand: function () {
											this.getStore().reload();
										}
									}
								}
							]
						},
						{
							xtype: 'panel',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							title: PSAFS.i18n.text.dashboard.protocolOverviewPortlet.fieldcontainer.responsibleNextStep.TITLE,
							margin: '2 0 0 0',
							reference: 'responsibleNextStepContainer',
							defaults: {
								xtype: 'bcDisplayField',
								cls: 'right-aligned-displayField',
								height: 19,
								width: 276,
								labelWidth: 200
							}
						},
						{
							xtype: 'panel',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							title: PSAFS.i18n.text.dashboard.protocolOverviewPortlet.fieldcontainer.inProtocolStatus.TITLE,
							reference: 'protocolStatusContainer',
							defaults: {
								xtype: 'bcDisplayField',
								cls: 'right-aligned-displayField',
								height: 19,
								width: 276,
								labelWidth: 200
							}
						}
					]
				})()
			}
		]
	}
});
