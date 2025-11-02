/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 24.01.2018
 */
Ext.define('PSAFS.view.customer.care.CustomerCareSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerCareSubTab',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.customer.care.CustomerCareSubTabController',
		'PSAFS.view.customer.care.CustomerCareSubTabViewModel',
		'PSAFS.view.customer.care.utils.CustomerCareForm'
	],

	controller: /*  */ 'psafsCustomerCareSubTabController',
	viewModel: { type: 'psafsCustomerCareSubTabViewModel' },

	title: PSAFS.i18n.text.customer.title.CAREBY,

	closable: false,

	modeHolder: true,
	bind: {
		mode: '{customerCareMode}'
	},

	layout: {
		type: 'fit'
	},

	listeners: {
		render: 'onRefresh'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				modeBehavior: '{modifyModeBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		})
	],

	items: [
		{
			xtype: 'psafsCustomerCareForm',
			bindToRecord: 'customerCareData',
			scrollable: true,
			bind: {
				customerCareData: '{customerCareData}'
			}
		}
	]
});