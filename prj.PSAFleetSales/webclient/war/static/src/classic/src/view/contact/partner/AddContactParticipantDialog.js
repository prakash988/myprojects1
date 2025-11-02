/**
 * AddContactParticipantDialog
 *
 * @author Sreeraj Rajappan
 * @since 07-02-2018
 */
Ext.define('PSAFS.view.contact.partner.AddContactParticipantDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsAddContactParticipantDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactParticipantOTOModel',
		'PSAFS.view.contact.partner.AddContactParticipantDialogController',
		'PSAFS.view.contact.partner.AddContactParticipantDialogViewModel'
	],

	controller: 'psafsAddContactParticipantDialogController',
	viewModel: {
		type: 'psafsAddContactParticipantDialogViewModel'
	},

	width: 450,
	height: 250,
	closable: false,
	constrain: true,
	modal: true,
	resetOnShow: false,

	modeHolder: true,
	autoForceMode: true,
	bind: {
		mode: '{participantDlgMode}'
	},

	validateOnShow: true,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'participantDlgRecord',
		markEditableFields: true,
		trackResetOnLoad: false,
		buttons: [
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onParticipantDlgEdit',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{editBtnModeBehavior}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onParticipantDlgSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				disabled: true,
				bind: {
					disabled: '{isSaveBtnDisabled}'
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onParticipantDlgCancel',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onParticipantDlgClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bodyStyle: 'background-color: #f1f1f1;',
		defaults: {
			xtype: 'bcTextField',
			labelWidth: 80,
			height: 22,
			margin: '3 0 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				editable: true,
				hideTrigger: true,
				forceSelection: true,
				queryParam: 'query',
				minChars: 3,
				defaultBindProperty: null,
				fieldLabel: PSAFS.i18n.text.common.field.label.SALUTATION,
				metadata: PSAFS.modelGen.contact.ContactParticipantOTOModel.metadata.salutation,
				bind: {
					store: '{salutationStore}',
					selection: '{selectedSalutation}'
				}
			},
			{
				fieldLabel : PSAFS.i18n.text.common.field.label.FIRSTNAME,
				metadata : PSAFS.modelGen.contact.ContactParticipantOTOModel.metadata.firstName,
				allowBlank: false
			},
			{
				fieldLabel : PSAFS.i18n.text.common.field.label.LASTNAME,
				metadata : PSAFS.modelGen.contact.ContactParticipantOTOModel.metadata.lastName,
				allowBlank: false
			},
			{
				fieldLabel : PSAFS.i18n.text.common.field.label.EMAIL,
				vtype : 'email',
				metadata : PSAFS.modelGen.contact.ContactParticipantOTOModel.metadata.email
			},
			{
				fieldLabel : PSAFS.i18n.text.common.field.label.PHONE,
				metadata : PSAFS.modelGen.contact.ContactParticipantOTOModel.metadata.phone
			}
		]
	}
});