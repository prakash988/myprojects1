/**
 * CustomerProfile SubTab
 *
 * @author Sreeraj Rajappan
 * @since 07-11-2017
 */
Ext.define('PSAFS.view.customer.profile.CustomerProfileSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerProfileSubTab',


	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerProfileDataOTOModel',
		'PSAFS.view.customer.profile.CustomerProfileBody',
		'PSAFS.view.customer.profile.CustomerProfileSubTabController',
		'PSAFS.view.customer.profile.CustomerProfileSubTabViewModel'
	],

	viewModel: { type: 'psafsCustomerProfileSubTabViewModel' },
	controller: /*  */ 'psafsCustomerProfileSubTabController',

	closable: false,
	title: PSAFS.i18n.text.customer.title.PROFILE,

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{profileSlaveTabMode}'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
			bind: {
				permissionLevel: '{modificationPermissionLevel}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		})
	],

	items: [
		{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			autoScroll: true,
			items: [
				{
					xtype: 'psafsCustomerProfileBody',
					cls: 'topPaddingZero',
					listeners: {
						yearchanged: 'onYearChanged'
					}
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox'
					},
					width: 460,
					margin: '-10 0 0 15',
					padding: 0,
					items: [
						{
							xtype: 'bcFormPanel',
							bindToRecord: 'customerProfileData',
							layout: 'vbox',
							minHeight: 80,
							defaults: {
								xtype: 'bcDisplayField',
								labelWidth: 180
							},
							items: [
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.CREATEBYUSERNAME,
									metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerProfileCreatedByUserName
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.CREATEAT,
									metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerProfileCreatedAt
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.CHANGEBYUSERNAME,
									metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerProfileChangedByUserName
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.CHANGEAT,
									metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerProfileChangedAt
								}
							]
						}
					]
				}
			]
		}
	]
});