/**
 * Customer Payment Term Approval Detail Dialog
 *
 * @author petr.darbujan
 * @since 10.05.2023
 */
Ext.define('PSAFS.view.customer.paymentterm.approval.dialog.CustomerPaymentTermApprovalDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerPaymentTermApprovalDetailDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.TextArea',
		'BC.utils.DateUtils',
		'Ext.form.FieldSet',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTOModel'
	],

	config: {
		/** @cfg {PSAFS.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationStringCellValueOTO} stateCellValue*/
		stateCellValue: null,

		/** @cfg {String} dataLabel  - the name of the dynamic column*/
		dataLabel: null
	},

	viewModel: {
		data: {
			dialogData: null
		}
	},

	title: PSAFS.i18n.text.view.paymentTerm.approval.dialog.PaymentTermCommentDialog.TITLE,

	width: 600,

	listeners: {
		beforeshow: function (cmp) {
			cmp.readCustomerPaymentTermApprovalDetail(cmp);
		}
	},

	form: {
		bindToRecord: 'dialogData',
		bbar: [
			'->',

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
			labelWidth: 180
		},
		items: [
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.paymentTerm.approval.dialog.CustomerPaymentTermApprovalDetailDialog.field.CUSTOMERLEGALNAME,
				metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTOModel.metadata.customerLegalName,
				fieldStyle: ' font-weight: bold;',
				renderer: function (value, metaData) {
					const cmp = this.up('psafsCustomerPaymentTermApprovalDetailDialog'),
						vm = cmp.lookupViewModel(),
						dialogData = vm.get('dialogData');
					if (Ext.isEmpty(value)) {
						return '';
					}
					return value + ' (' + dialogData[PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTOModel.metadata.customerRelationType.name].text + ')';
				}
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: null,
				metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTOModel.metadata.paymentTermLeadTimeTypeName,
				fieldStyle: ' font-weight: bold; color: grey;',
				renderer: function (value, metaData) {
					const cmp = this.up('psafsCustomerPaymentTermApprovalDetailDialog'),
						vm = cmp.lookupViewModel(),
						dialogData = vm.get('dialogData');
					if (Ext.isEmpty(value)) {
						return '';
					}
					if (dialogData[PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTOModel.metadata.paymentTermLeadTimeDays.name]) {
						return value + ', ' + dialogData[PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTOModel.metadata.paymentTermLeadTimeDays.name] + ' ' + PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.leadTimeInDays.DAYS ;
					}
					return value;
				}
			},
			{
				xtype: 'fieldset',
				minHeight: 120,
				margin: '20 4 0 0',
				title: PSAFS.i18n.text.view.paymentTerm.approval.dialog.CustomerPaymentTermApprovalDetailDialog.field.COMMENT,
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcDisplayField',
						fieldLabel: null,
						fieldStyle: ' color: grey;',
						metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTOModel.metadata.changedAt,
						renderer: function (value, metaData) {
							if (Ext.isEmpty(value)) {
								return '';
							}
							return BC.utils.DateUtils.formatDate(value, EXT.i18n.Localizator.dateFormat + ' | H:i');
						}
					},
					{
						xtype: 'bcDisplayField',
						fieldLabel: null,
						bind: {
							fieldLabel: '{dialogData.changedByUserName}'
						},
						metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTOModel.metadata.authorizationState,
						labelStyle: ' font-weight: bold;',
						iconMapper: PSAFS.IconClassMap
					},
					{
						xtype: 'bcDisplayField',
						fieldLabel: null,
						fieldStyle: ' color: grey;',
						metadata: PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTOModel.metadata.comment
					}
				]
			},


		]
	},

	readCustomerPaymentTermApprovalDetail: function (cmp) {
		const v = this,
			vm = this.lookupViewModel(),
			params = { authorizationId: this.getStateCellValue().customerPaymentTermApprovalAuthorizationId };


		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/paymentTerm/readCustomerPaymentTermApprovalDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type {PSAFS.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTO} */
				const data = result.data;

				if (result.success && data) {
					vm.set('dialogData', data);
					cmp.setTitle(PSAFS.i18n.text.view.paymentTerm.approval.dialog.PaymentTermCommentDialog.TITLE + ' - ' + cmp.getDataLabel() + ' - ' + data[PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationDetailOTOModel.metadata.authorizationGroupName.name]);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},
});