/**
 * CustomerInterestSubTab
 *
 * @author Sreeraj Rajappan
 * @since 17-11-2017
 */
Ext.define('PSAFS.view.customer.interest.CustomerInterestSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerInterestSubTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.FormPanel',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldContainer',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.customer.interest.CustomerInterestSubTabController',
		'PSAFS.view.customer.interest.CustomerInterestSubTabViewModel'
	],

	viewModel: {
		type: 'psafsCustomerInterestSubTabViewModel'
	},

	controller: 'psafsCustomerInterestSubTabController',

	closable: false,
	title: PSAFS.i18n.text.customer.title.INTERESTS,

	layout: {
		type: 'fit'
	},

	listeners: {
		render: 'onRefresh'
	},

	getInterestCheckBox: function () {
		return {
			xtype: 'bcCheckBox'
		}
	},

	modeHolder: true,
	bind: {
		mode: '{interestSlaveTabMode}'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				modeBehavior: '{editBtnModeBehavior}'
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
			xtype: 'bcFormPanel',
			markEditableFields: true,
			layout: 'vbox',
			minHeight: 80,
			scrollable: true,
			fieldDefaults:{
				labelWidth: 140
			},
			defaults: {
				xtype: 'fieldcontainer'
			}
		}
	]
});