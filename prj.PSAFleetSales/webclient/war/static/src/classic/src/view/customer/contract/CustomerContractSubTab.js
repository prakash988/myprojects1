/**
 * Customer Contract SubTab
 *
 * @author petr.darbujan
 * @since 20.03.2018
 */
Ext.define('PSAFS.view.customer.contract.CustomerContractSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerContractSubTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerContractDataOTOModel',
		'PSAFS.view.customer.contract.CustomerContractBody',
		'PSAFS.view.customer.contract.CustomerContractSubTabController',
		'PSAFS.view.customer.contract.CustomerContractSubTabViewModel'
	],

	viewModel: { type: 'psafsCustomerContractSubTabViewModel' },
	controller: /*  */ 'psafsCustomerContractSubTabController',

	title: PSAFS.i18n.keys.customer.title.CONTRACT,

	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},

	/**
	 * @event carbonuslist
	 * @param {Date} validSince
	 * @param {Date} validUntil
	 * Fires when user clicked on totalPaidApplicationCount link in a contract body
	 */

	listeners: {
		render: 'onRefresh'
	},

	tbar: [
		{
			xtype: 'toolbar',
			width: 520,
			margin: 0,
			padding: 0,
			items: [
				PSAFS.component.Button.createButtonEdit({
					handler: 'onContractEdit',
					hidden: true,
					bind: {
						modeBehavior: '{mbContractModification}'
					}
				}),
				PSAFS.component.Button.createButtonSave({
					handler: 'onContractSave',
					formBind: true,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
				}),
				PSAFS.component.Button.createButtonCancel({
					handler: 'onContractCancel',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
				}),
				PSAFS.component.Button.createButtonNew({
					handler: 'onNewContract',
					text: PSAFS.i18n.keys.customer.contract.btn.CREATECONTRACT,
					hidden: true,
					bind: {
						modeBehavior: '{mbContractCreation}'
					}
				}),
				PSAFS.component.Button.createButtonNew({
					handler: 'onNewContractWizard',
					text: PSAFS.i18n.keys.customer.contract.btn.CREATECONTRACT,
					hidden: true,
					bind: {
						modeBehavior: '{mbContractCreationWizard}'
					}
				}),
				PSAFS.component.Button.createButtonDelete({
					handler: 'onDeleteContract',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
					hidden: true,
					bind: {
						modeBehavior: '{mbContractDelete}'
					}
				}),
				{
					xtype: 'bcDisplayField',
					metadata: PSAFS.modelGen.customer.CustomerContractDataOTOModel.metadata.masterCustomerContractDescription,
					bind: {
						value: '{contractData.masterCustomerContractDescription}'
					}
				}
			]
		},
		{
			xtype: 'container',
			height: 30,
			border: false,
			items: [
				{
					xtype: 'bcKeyValueCombo',
					labelWidth: 150,
					width: 540,
					margin: '0 0 0 10',
					fieldLabel: PSAFS.i18n.keys.customer.contract.field.label.CUSTOMERCONTRACT,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForViewOnly,
					modePda: 'test',
					forceSelection: true,
					queryMode: 'local',
					bind: {
						selection: '{selectedContract}',
						store: '{contractListStore}'
					},
					listeners: {
						change: 'onContractChange'
					},
					listConfig: {
						minWidth: 440
					}
				}
			]
		},
		{
			xtype: 'container',
			flex: 1,
			layout: {
				type: 'hbox'
			},
			items: [
				{
					xtype: 'bcDisplayField',
					metadata: PSAFS.modelGen.customer.CustomerContractDataOTOModel.metadata.customerContractState,
					iconMapper: PSAFS.IconClassMap, //.BCnCustomerContractState,
					iconOnly: true,
					bind: {
						value: '{contractData.customerContractState}'
					}
				},
				{
					xtype: 'bcDisplayField',
					style: 'font-weight : bold;',
					margin: '0 0 0 5',

					bind: '{contractData.customerContractTypeName}'
				}
			]
		}
	],

	items: [
		{
			xtype: 'psafsCustomerContractBody',
			reference: 'customerContractBody',
			listeners: {
				carbonuslist: 'onCarBonusList'
			}
		}
	]
});