/**
 * Email Notification Configuration Dialog
 *
 * @author ilja.meleskevic
 * @since 20.06.2023
 */
Ext.define('PSAFS.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsEmailNotificationConfigurationDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.field.Display',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.email.EmailNotificationConfigurationDetailOTOModel',
		'PSAFS.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialogController',
		'PSAFS.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialogViewModel'
	],


	viewModel: { type: 'psafsEmailNotificationConfigurationDialogViewModel' },
	controller: /*  */ 'psafsEmailNotificationConfigurationDialogController',


	modal: true,
	modeHolder: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}',
		title: '{dialogTitle}'
	},
	listeners: {
		render: 'onRefresh'
	},
	layout: 'vbox',

	form: {
		bindToRecord: 'emailNotificationConfigurationDetail',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					permissionLevel: '{emailNotificationConfigurationDetail.' + PSAFS.modelGen.admin.email.EmailNotificationConfigurationDetailOTOModel.metadata.emailNotificationConfigurationDeletionPermissionLevel.name + '}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{emailNotificationConfigurationDetail.' + PSAFS.modelGen.admin.email.EmailNotificationConfigurationDetailOTOModel.metadata.emailNotificationConfigurationModificationPermissionLevel.name + '}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelEdit',
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function () {
					this.up('bcFormDialogWindow').destroy();
				}
			})
		],

		fieldDefaults: {
			labelWidth: 250,
			fieldStyle: 'width: 350px;',
			padding: '0 10 0 0',
			grow: true
		},
		items: [
			{
				xtype: 'bcComboBox',
				reference: 'emailNotificationComboboxMarket',
				fieldLabel: PSAFS.i18n.text.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialog.comboBox.MARKET,
				metadata: PSAFS.modelGen.admin.email.EmailNotificationConfigurationDetailOTOModel.metadata.market,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel:PSAFS.modelGen.admin.email.EmailNotificationConfigurationDetailOTOModel.metadata.marketFieldPermissionLevel,
				defaultBindProperty: 'selection',
				listeners: {
					change: 'onMarketSelect'
				},
				bind: {
					store: '{marketStore}'
				},
			},
			{
				xtype: 'bcComboBox',
				reference: 'emailNotificationComboboxUser',
				fieldLabel: PSAFS.i18n.text.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialog.comboBox.USER,
				metadata: PSAFS.modelGen.admin.email.EmailNotificationConfigurationDetailOTOModel.metadata.user,
				defaultBindProperty: 'selection',
				editable: true,
				forceSelection: true,
				hideTrigger: true,
				minChars: 3,
				queryCaching: false,
				queryParam: 'query',
				listeners: {
					change: 'onUserSelect'
				},
				bind: {
					store: '{userStore}',
					disabled: '{userFieldDisabled}'
				},
			},
			{
				xtype: 'bcTextField',
				reference: 'emailNotificationComboboxEmail',
				fieldLabel: PSAFS.i18n.text.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialog.comboBox.EMAIL,
				metadata: PSAFS.modelGen.admin.email.EmailNotificationConfigurationDetailOTOModel.metadata.email,
				allowBlank: false,
				vtype: 'email',
				bind: {
					value: 'emailNotificationConfigurationDetail.email',
					disabled: '{emailTextFieldDisabled}'
				}
			},
			{
				xtype: 'displayfield',
				fieldLabel: PSAFS.i18n.text.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialog.displayField.EVENTGROUPS,
			},
			{
				xtype: 'container',
				reference: 'emailNotificationEventGroupList',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
			}
		]
	}
});