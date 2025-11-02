/**
 * CustomerAddressDetailsSlaveTab
 *
 * @author Sreeraj Rajappan
 * @since 04-10-2017
 */
Ext.define('PSAFS.view.customer.address.CustomerAddressSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerAddressSubTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerAddressDataOTOModel',
		'PSAFS.view.customer.address.CustomerAddressSubTabController',
		'PSAFS.view.customer.address.CustomerAddressSubTabViewModel',
		'PSAFS.view.customer.address.CustomerAddressBody'
	],

	viewModel: { type: 'psafsCustomerAddressSubTabViewModel' },
	controller: /*  */ 'psafsCustomerAddressSubTabController',

	closable: false,
	title: PSAFS.i18n.text.customer.title.ADDRESSDATA,

	layout: {
		type: 'fit'
	},

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{addressSlaveTabMode}'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{editBtnMB}'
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
					xtype: 'psafsCustomerAddressBody',
					cls: 'topPaddingZero',
					listeners: {
						datachanged: 'onDataChanged'
					}
					// googleMaps: true
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox'
					},
					width: 420,
					margin: '-10 0 0 15',
					padding: 0,
					items: [
						{
							xtype: 'bcFormPanel',
							bindToRecord: 'customerAddressData',
							layout: 'vbox',
							minHeight: 80,
							defaults: {
								xtype: 'bcDisplayField',
								labelWidth: 240
							},
							items: [
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.CREATEBYUSERNAME,
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerAddressCreatedByUserName
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.CREATEAT,
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerAddressCreatedAt
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.CHANGEBYUSERNAME,
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerAddressChangedByUserName
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.CHANGEAT,
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerAddressChangedAt
								}
							]
						}
					]
				}
			]
		}
	]
});