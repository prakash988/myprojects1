/**
 * Customer Payment Term Approval - Dialog
 *
 * @author petr.darbujan
 * @since 05.05.2023
 */
Ext.define('PSAFS.view.customer.paymentterm.approval.dialog.CustomerPaymentTermApprovalDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerPaymentTermApprovalDialog',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.TextArea',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationITOModel'
	],

	config: {
		/** @cfg {PSAFS.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationStateCellValueOTO} stateCellValue*/
		stateCellValue: null,

		/** @cfg {String} dataLabel  - the name of the dynamic column*/
		dataLabel: null
	},

	width: 500,

	listeners: {
		beforeshow: function () {
			this.setTitle(PSAFS.i18n.text.view.paymentTerm.approval.dialog.PaymentTermApprovalDialog.TITLE + ' - ' + this.getDataLabel());
		}
	},

	form: {
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: function (btn) {
					btn.up('bcFormDialogWindow').onStateModificationDialogOk();
				},
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function (btn) {
					btn.up('bcFormDialogWindow').destroy();
				},
				modeBehavior: null
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			labelWidth: 160
		},
		items: [
			{
				xtype: 'bcBooleanCombo',
				metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationITOModel.metadata.approved,
				fieldLabel: PSAFS.i18n.text.view.paymentTerm.approval.dialog.PaymentTermApprovalDialog.MSG_DECISION_QUESTION,
				labelAlign: 'top',
				allowBlank: false,
				listeners: {
					select: function (component, newValue) {
						let commentTextArea = component.up('bcFormPanel').getComponent('commentTextArea'),
							value = BC.utils.RecordUtils.idOf(newValue);
						if (value === false) {
							commentTextArea.setAllowBlank(false);
						} else {
							commentTextArea.setAllowBlank(true);
						}
					}
				},
			},
			{
				xtype: 'bcTextArea',
				metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationITOModel.metadata.comment,
				fieldLabel: PSAFS.i18n.text.view.paymentTerm.approval.dialog.PaymentTermApprovalDialog.field.COMMENT,
				labelAlign: 'top',
				height: '120',
				itemId: 'commentTextArea',
			}
		]
	},

	onStateModificationDialogOk: function () {
		const v = this,
			vm = this.lookupViewModel();

		/** @type {PSAFS.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationITO} */
		let params = this.getForm().getValues();

		params.customerPaymentTermApprovalAuthorizationId = this.getStateCellValue().customerPaymentTermApprovalAuthorizationId;


		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/paymentTerm/modifyCustomerPaymentTermApprovalAuthorization.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				if (result.success) {
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}
					v.setLoading(false);
					v.destroy();
				}
			})
			.done();
	}
});