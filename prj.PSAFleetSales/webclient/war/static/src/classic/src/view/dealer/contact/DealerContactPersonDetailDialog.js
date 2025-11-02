/**
 * DealerContactPersonDetailDialog
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2017
 */
Ext.define('PSAFS.view.dealer.contact.DealerContactPersonDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsDealerContactPersonDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerPersonDetailOTOModel',
		'PSAFS.view.dealer.contact.DealerContactPersonDetailDialogController',
		'PSAFS.view.dealer.contact.DealerContactPersonDetailDialogViewModel'
	],

	viewModel: {
		type: 'psafsDealerContactPersonDetailDialogViewModel'
	},

	controller: 'psafsDealerContactPersonDetailDialogController',

	useDefaultPadding: true,

	width: 500,
	closable: false,
	constrain: true,
	modal: true,
	resetOnShow: false,
	modeHolder: true,
	autoForceMode: true,

	bind: {
		mode: '{dealerContactPersonDialogMode}'
	},
	validateOnShow: true,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'dealerContactPersonDialogData',
		markEditableFields: true,
		trackResetOnLoad: false,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				modeBehavior: undefined,
				bind: {
					behavior: '{dealerPersonsModificationBehavior}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				margin: '0',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bodyStyle: 'background-color: #f1f1f1;',
		defaults: {
			xtype: 'bcDisplayField',
			labelWidth: 110,
			align: 'left',
			margin: '3 0 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		items: [
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.dealer.field.label.ACTIVE,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
				metadata: PSAFS.modelGen.dealer.DealerPersonDetailOTOModel.metadata.active
			},
			{
				fieldLabel: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
				metadata: PSAFS.modelGen.dealer.DealerPersonDetailOTOModel.metadata.ssoUserIdent
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.common.field.label.JOB,
				editable: true,
				hideTrigger: true,
				metadata: PSAFS.modelGen.dealer.DealerPersonDetailOTOModel.metadata.job,
				minChars: 3,
				queryParam: 'query',
				bind: {
					store: '{jobListStore}'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.common.field.label.SALUTATION,
				editable: true,
				hideTrigger: true,
				metadata: PSAFS.modelGen.dealer.DealerPersonDetailOTOModel.metadata.salutation,
				minChars: 3,
				queryParam: 'query',
				bind: {
					store: '{salutationStore}'
				}
			},
			{
				fieldLabel: PSAFS.i18n.text.common.field.label.FIRSTNAME,
				metadata: PSAFS.modelGen.dealer.DealerPersonDetailOTOModel.metadata.firstName
			},
			{
				fieldLabel: PSAFS.i18n.text.common.field.label.LASTNAME,
				metadata: PSAFS.modelGen.dealer.DealerPersonDetailOTOModel.metadata.lastName
			},
			{
				xtype: 'bcTextField',
				vtype: 'email',
				fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
				metadata: PSAFS.modelGen.dealer.DealerPersonDetailOTOModel.metadata.email
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
				metadata: PSAFS.modelGen.dealer.DealerPersonDetailOTOModel.metadata.phone
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.MOBILE,
				metadata: PSAFS.modelGen.dealer.DealerPersonDetailOTOModel.metadata.mobile,
				margin: '3 0 3 0'
			}
		]
	}
});