/**
 * Central Account List Dialog
 *
 * @author ilja.meleskevic
 * @since 11/07/2024
 */
Ext.define('PSAFS.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCentralAccountListDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.multiselector.MultiSelectorField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel',
		'PSAFS.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialogController',
		'PSAFS.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialogViewModel'
	],

	viewModel: { type: 'psafsCentralAccountListDialogViewModel' },
	controller: /*  */ 'psafsCentralAccountListDialogController',

	title: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialog.TITLE,

	modal: true,
	modeHolder: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}'
	},
	listeners: {
		render: 'onRefresh'
	},
	layout: 'fit',
	width: 800,

	form: {
		bindToRecord: 'centralAccountListDetail',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					permissionLevel: '{centralAccountListDetail.' + PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel.metadata.centralAccountDeletionPermissionLevel.name + '}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{centralAccountListDetail.' + PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel.metadata.centralAccountModificationPermissionLevel.name + '}'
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
			labelWidth: 200

		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.MARKET,
				metadata: PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel.metadata.market,
				permissionLevel: PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel.metadata.marketFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForCreateOnly,
				forceSelection: true,
				queryCaching: false,
				defaultBindProperty: 'selection',
				listeners: {
					select: 'onMarketSelect'
				},
				bind: {
					store: '{marketStore}'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.BRAND,
				metadata: PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel.metadata.mandant,
				defaultBindProperty: 'selection',
				queryCaching: false,
				listeners: {
					change: 'onMandantSelect'
				},
				bind: {
					store: '{mandantStore}',
					behavior: '{mandantBehavior}'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				emptyText: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialog.rrdiSearchField.EMPTYTEXT,
				queryParam: 'searchPattern',
				minChars: 2,
				required: true,
				allowBlank: false,
				hideTrigger: false,
				queryCaching: false,
				forceSelection: true,
				searchSupport: true,
				disabled: true,
				bind: {
					selection: '{selectedRrdiMember}',
					store: '{findRrdiNumbersStore}',
					behavior: '{rrdiSearchBehavior}'
				},
				listeners: {
					select: 'onRrdiMemberSelect'
				},

				tpl: Ext.create('Ext.XTemplate',
					'<tpl for=".">',
					'<div class="x-boundlist-item" style="margin:7px 0px; border-bottom:1px solid #f0f0f0;">',
					'<tpl if="rrdiNumberUsed">',
					'<span style="color:#ccc;"> {text}</span>',
					'<tpl else>',
					'{text}',
					'</tpl>',
					'</div>',
					'</tpl>'
				)
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialog.fieldLabel.ACCOUNTNAME,
				metadata: PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel.metadata.accountName,
				bind: {
					value: 'centralAccountListDetail.accountName'
				}
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialog.fieldLabel.RRDINUMBER,
				metadata: PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel.metadata.rrdiNumber,
				bind: {
					value: 'centralAccountListDetail.rrdiNumber'
				}
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialog.fieldLabel.WEBDACNUMBER,
				metadata: PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel.metadata.webdacNumber,
				bind: {
					value: 'centralAccountListDetail.webdacNumber'
				}
			},
			{
				xtype: 'bcMultiSelectorField',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialog.fieldLabel.AVAILABLESALESTYPES,
				metadata: PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel.metadata.protocolSalesTypeList,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				allowBlank: false,
				multiSelector: {
					selectToolConfig: BC.component.Button.createButtonChoose({
						formLine: true
					}),
					search: {
						bind: {
							store: '{availableProtocolSalesTypeListStore}'
						}
					},
					height: 100,
					maxHeight: 250
				}
			}
		]
	}
});