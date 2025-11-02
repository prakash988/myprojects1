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
		'BC.utils.BehaviorUtils',
		'PSAFS.component.Button',
		'PSAFS.i18n',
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
				behavior: '{editBtnBehavior}'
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
		{ xtype: 'psafsCustomerProfileBody'}
	]
});