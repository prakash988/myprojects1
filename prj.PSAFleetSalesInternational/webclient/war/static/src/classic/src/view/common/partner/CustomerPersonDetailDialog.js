/**
 * CustomerPersonDetailDialog
 *
 * @author Sreeraj Rajappan
 * @since 29-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerPersonDetailDialog',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.common.partner.CustomerPersonDetailDialogController',
		'PSAFS.view.common.partner.CustomerPersonDetailDialogViewModel',
		'PSAFS.view.common.partner.DealerContactPersonDetailForm'
	],

	uses: [
		'PSAFS.view.customer.CustomerDetailTab'
	],

	viewModel: { type: 'psafsCustomerPersonDetailDialogViewModel' },
	controller: 'psafsCustomerPersonDetailDialogController',

	width: 1050,
	closable: false,
	modal: true,
	validateOnShow: true,

	lazyItems: [
		{
			xtype: 'psafsCustomerPersonDetailDialog',
			lazyConfigName: 'secretaryContactDialog'
		}
	],

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
	},

	title: PSAFS.i18n.text.common.title.CONTACTPERSON,

	modeHolder: true,
	// autoForceMode: true,
	bind: {
		mode: '{dialogMode}'
	},

	cls: 'adjust-subTab-dlg-position',

	form: {
		xtype: 'psafsDealerContactPersonDetailForm',
		bindToRecord: 'dialogRecord',
		bbar:  [
			PSAFS.component.Button.createButtonDelete({
				handler: function(){
					this.up('psafsCustomerPersonDetailDialog').getController().onCustomerPersonDialogItemDelete()
				},
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{deleteBtnModeBehavior}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: function(){
					this.up('psafsCustomerPersonDetailDialog').getController().onCustomerPersonDialogEdit()
				},
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{editBtnModeBehavior}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: function(){
					this.up('psafsCustomerPersonDetailDialog').getController().onCustomerPersonDialogSave()
				},
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: function(){
					this.up('psafsCustomerPersonDetailDialog').getController().onCustomerPersonDialogCancel()
				},
				margin: '0',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function(){
					this.up('psafsCustomerPersonDetailDialog').getController().onCustomerPersonDialogClose()
				},
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			})
		],
		bind: {
			fieldDescriptorList: '{dialogRecord.fieldDescriptorList}'
		}
	}
});