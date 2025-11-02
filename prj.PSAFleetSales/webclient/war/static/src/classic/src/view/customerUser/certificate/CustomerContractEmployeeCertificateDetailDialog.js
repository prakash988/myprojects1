/**
 * Customer Contract Employee Certificate Detail Dialog
 *
 * @author adam.dressler
 * @since 08.03.2018
 */
Ext.define('PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerContractEmployeeCertificateDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel',
		'PSAFS.modelGen.customer.contract.NewCustomerContractEmployeeCertificateITOModel',
		'PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateDetailDialogController',
		'PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateDetailDialogViewModel'
	],

	title: PSAFS.i18n.text.customer.contract.employeecontract.title.CUSTOMERCONTRACTEMPLOYEECERTIFICATEDETAIL,

	controller: /*  */ 'psafsCustomerContractEmployeeCertificateDetailDialogController',
	viewModel: { type: 'psafsCustomerContractEmployeeCertificateDetailDialogViewModel' },

	listeners: {
		show: 'onCertificateDialogShow'
	},

	width: 500,
	height: 300,

	modeHolder: true,
	bind: {
		title: PSAFS.i18n.text.customer.contract.employeecontract.title.CUSTOMERCONTRACTEMPLOYEECERTIFICATEDETAIL + ' - ' + '{modeLabel}',
		mode: '{employeeCertificateDialogMode}'
	},

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		bindToRecord: 'employeeCertificate',
		style: 'background: white;',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onCertificateDelete',
				hidden: true,
				bind: {
					modeBehavior: '{certificateDeletePermission}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onCertificateDialogEdit',
				hidden: true,
				bind: {
					modeBehavior: '{certificateEditPermission}'
				}
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCertificateDialogClose'
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onCertificateDialogSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCertificateDialogCancel',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			})
		],
		fieldDefaults: {
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
			labelWidth: 180
		},
		items: [
			{
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly,
				bind: {
					html: '{currentCertificateInfo}'
				},
				margin: '0 0 8 0'
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.FIRSTNAME,
				metadata: PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel.metadata.firstName
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.LASTNAME,
				metadata: PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel.metadata.lastName
			},
			{
				xtype: 'fieldcontainer',
				fieldLabel: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.STREETANDNUMBER,
				layout: 'hbox',
				items: [
					{
						xtype: 'bcTextField',
						metadata: PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel.metadata.street,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						flex: 1
					},
					{
						xtype: 'bcTextField',
						margin: '2 0 0 5',
						metadata: PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel.metadata.streetNumber,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						width: 80
					}
				]
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.CITY,
				metadata: PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel.metadata.city
			},
			{
				xtype: 'bcTextField',
				metadata: PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel.metadata.zip,
				fieldLabel: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.ZIP
			},
			{
				xtype: 'bcKeyValueCombo',
				metadata: PSAFS.modelGen.customer.contract.NewCustomerContractEmployeeCertificateITOModel.metadata.employeeCertificateCount,
				fieldLabel: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.EMPLOYEECERTIFICATECOUNT,
				maxWidth: 240,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly,
				queryMode: 'local',
				bind: {
					store: '{employeeCertificationAccountStore}'
				}
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.customer.contract.employeecertificate.field.label.ISUSED,
				metadata: PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel.metadata.isUsed,
				modeBehavior: BC.utils.BehaviorUtils.createModeBehavior(
					BC.utils.BehaviorUtils.behaviors.DISABLED, 	// view mode
					BC.utils.BehaviorUtils.behaviors.ENABLED, 	// edit mode
					BC.utils.BehaviorUtils.behaviors.HIDDEN 	// create mode
				)
			}
		]
	}
});