/**
 * NewCustomer Wizard
 *
 * @author petr.darbujan
 * @since 15.02.2018
 */
Ext.define('PSAFS.view.customer.NewCustomerWizard', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsNewCustomerWizard',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.view.tab.SlaveTabPanel',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.view.customer.NewCustomerWizardController',
		'PSAFS.view.customer.NewCustomerWizardViewModel'
	],

	uses: [
		'PSAFS.view.customer.CustomerDetailTab',
		'PSAFS.view.customer.new.NewCustomerAddressStep',
		'PSAFS.view.customer.new.NewCustomerCareStep',
		'PSAFS.view.customer.new.NewCustomerContactPersonStep',
		'PSAFS.view.customer.new.NewCustomerContactStep',
		'PSAFS.view.customer.new.NewCustomerProfileStep'
	],

	viewModel: { type: 'psafsNewCustomerWizardViewModel' },
	controller: /*  */ 'psafsNewCustomerWizardController',

	title: 'Customer wizard',

	listeners: {
		render: 'onRefresh'
	},

	modal: true,

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
	},

	closable: false,
	closeAction: 'hide',
	layout: 'fit',
	width: 1320,
	height: 620,

	modeHolder: true,
	bind: {
		title: '{wizardTitle}',
		mode: '{newCustomerWizardMode}'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonCancel({
			handler: 'onWizardCancel'
		}),
		PSAFS.component.Button.createButtonPrevious({
			modeBehavior: null,
			handler: 'onWizardPrevious',
			bind: { hidden: '{isBtnPreviousHidden}' }
		}),
		PSAFS.component.Button.createButtonNext({
			modeBehavior: null,
			handler: 'onWizardNext',
			disabled: true,
			bind: {
				hidden: '{isBtnNextHidden}',
				disabled: '{!isActiveTabValid}'
			},
			reference: 'btnNext'
		}),
		PSAFS.component.Button.createButtonOk({
			handler: 'onWizardFinish',
			hidden: true,
			disabled: true,
			bind: {
				text: '{btnFinishTitle}',
				hidden: '{!isBtnNextHidden}',
				disabled: '{!isActiveTabValid}'
			}
		})
	],

	items: [
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'slaveTabPanel',
			addMenuSeparator: false,
			header: {
				hidden: true
			},
			bind: {
				activeTab: '{activeStep}',
				tabPermissions: '{wizardPermissions}'
			},
			listeners: {
				tabchange: 'onStepChange'
			},
			defaults: {
				viewModel: {
					data: {
						slaveTabMode: BC.utils.BehaviorUtils.modes.create
					}
				},
				defaults: {
					listeners: {
						validitychange: function (form, isValid) {
							form.owner.up('psafsNewCustomerWizard').getController().activeTabValidityChanged(form.owner.up().xtype, isValid);
						}
					},
					defaults: {
						listeners: {
							validitychange: function (form, isValid) {
								form.owner.up('psafsNewCustomerWizard').getController().activeTabValidityChanged(form.owner.up().up().xtype, isValid);
							}
						}
					}
				}
			},
			tabItems: [
				{
					xtype: 'psafsNewCustomerAddressStep',
					padding: '10 0 0 0',
					header: false,
					tabPermissionName: 'step1'
				},
				{
					xtype: 'psafsNewCustomerCareStep',
					padding: '10 0 0 0',
					header: false,
					tabPermissionName: 'step2'
				},
				{
					xtype: 'psafsNewCustomerContactPersonStep',
					header: false,
					tabPermissionName: 'step3'
				},
				{
					xtype: 'psafsNewCustomerProfileStep',
					padding: '10 0 0 0',
					header: false,
					tabPermissionName: 'step4'
				},
				{
					xtype: 'psafsNewCustomerContactStep',
					header: false,
					tabPermissionName: 'step5'
				}
			]
		} //slaveTab end
	],

	/**
	 * @return {BC.view.tab.SlaveTabPanel}
	 */
	getSlaveTabPanel: function () {
		return this._tabPanel ? this._tabPanel : this._tabPanel = this.down('bcSlaveTabPanel');
	}
});