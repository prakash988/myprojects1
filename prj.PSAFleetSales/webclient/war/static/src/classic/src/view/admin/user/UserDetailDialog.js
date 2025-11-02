/**
 * News detail dialog
 *
 * @author adam.dressler
 * @since 05.12.2017
 */
Ext.define('PSAFS.view.admin.user.UserDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsUserDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.UserDetailOTOModel',
		'PSAFS.modelGen.admin.UserSalesAreaOTOModel'
	],

	closable: false,
	layout: 'fit',
	modal: true,
	width: 1130,
	modeHolder: true,
	bind: {
		mode: '{newsDialogMode}',
		title: PSAFS.i18n.text.admin.title.USERS + '{modeTitle}'
	},

	form: {
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		bindToRecord: 'userDetailRecord',
		markEditableFields: true,
		trackResetOnLoad: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		bbar: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					modeBehavior: '{userDeletePermission}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				text: PSAFS.i18n.text.admin.dialog.btn.label.MERGEUSERS,
				handler: 'onMergeUsers',
				bind: {
					modeBehavior: '{userMergePermission}'
				}
			}),
			PSAFS.component.Button.createButtonEdit({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				text: PSAFS.i18n.text.admin.dialog.title.CHANGEPASSWORD,
				handler: 'onPasswordChange'
			}),
			PSAFS.component.Button.createButtonSave({
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onSave'
			}),
			PSAFS.component.Button.createButtonEdit({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onEdit',
				bind: {
					modeBehavior: '{userModificationPermission}'
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onCancel'
			}),
			PSAFS.component.Button.createButtonClose({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onCancel'
			})],

		fieldDefaults: {
			labelWidth: 145,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
			bindOn: 'both'
		},

		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.FIRSTNAME,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.firstName
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.LASTNAME,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.lastName
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.admin.user.field.label.LOGINNAME,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.loginName
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.email,
				vtype: 'email'
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.phone
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.admin.user.field.label.ISACTIVE,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.isActive
			},
			{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				items: [
					{
						xtype: 'fieldset',
						title: PSAFS.i18n.keys.common.field.label.MANDANT.de_DE_P,
						margin: '5 5 0 0',
						flex: 1,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							style: 'text-overflow: ellipsis; overflow: hidden;',
							tooltip: true,
							labelWidth: 145
						},
						items: [
							{
								xtype: 'psafsFormDisplayField',
								fieldLabel: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
								name: 'ssoUserIdentP'
							},
							{
								xtype: 'psafsFormDisplayField',
								fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
								name: 'dealerNameAndNumberP'
							},
							{
								xtype: 'psafsFormDisplayField',
								fieldLabel: PSAFS.i18n.text.admin.user.field.label.CUSTOMERNAMEANDNUMBER,
								name: 'customerNameAndNumberP'
							},
							{
								xtype: 'bcKeyValueCombo',
								fieldLabel: PSAFS.i18n.text.admin.user.field.label.PEUGEOTUSERROLE,
								defaultBindProperty: 'selection',
								tooltip: null,
								name: 'userRoleP',
								queryMode: 'local',
								enumName: PSAFS.EnumMetadata.system.UserRole.systemName,
								listeners: {
									change: 'onPeugeotUserRoleSelectionChange'
								},
								bind: {
									store: '{userRoleStoreCitroen}'
								}
							},
							{
								xtype: 'bcGridPanel',
								title: '',
								height: 200,
								flex: 1,
								style: {
									border: '1px solid LightGray'
								},
								hidden: true,
								bind: {
									store: '{districtGridStorePeugeot}',
									hidden: '{peugeotDistrictGridHidden}',
									selection: '{districtSelectionPeugeot}'
								},
								tbar: [
									PSAFS.component.Button.createButtonNew({
										text: undefined,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
										handler: 'onNewPeugeotDistrict',
										highlight: true
									}),
									PSAFS.component.Button.createButtonDelete({
										modeBehavior: undefined,
										text: undefined,
										handler: 'onRemoveDistrictPeugeot',
										disabled: true,
										bind: {
											disabled: '{removePeugeotDistrictDisabled}'
										}
									})
								],
								columns: function () {
									var metaData = PSAFS.modelGen.admin.UserSalesAreaOTOModel.metadata,
										getCol = BC.utils.ClassicGridUtils.getColumnByType;

									return [
										getCol({
											text: PSAFS.i18n.text.common.field.label.SALESAREA,
											flex: 1,
											metadata: metaData.salesArea,
											renderer: function (value) {
												return value.text
											}
										})
									]
								}
							}
						]
					},
					{
						xtype: 'fieldset',
						margin: '5 5 0 5',
						flex: 1,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						title: PSAFS.i18n.keys.common.field.label.MANDANT.de_DE_C,
						defaults: {
							labelWidth: 145,
							style: 'text-overflow: ellipsis; overflow: hidden;',
							tooltip: true
						},
						items: [
							{
								xtype: 'psafsFormDisplayField',
								fieldLabel: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
								name: 'ssoUserIdentC'
							},
							{
								xtype: 'psafsFormDisplayField',
								fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
								name: 'dealerNameAndNumberC'
							},
							{
								xtype: 'psafsFormDisplayField',
								fieldLabel: PSAFS.i18n.text.admin.user.field.label.CUSTOMERNAMEANDNUMBER,
								name: 'customerNameAndNumberC'
							},
							{
								xtype: 'bcKeyValueCombo',
								enumName: PSAFS.EnumMetadata.system.UserRole.systemName,
								queryMode: 'local',
								fieldLabel: PSAFS.i18n.text.admin.user.field.label.CITROENUSERROLE,
								defaultBindProperty: 'selection',
								name: 'userRoleC',
								tooltip: null,
								listeners: {
									change: 'onCitroenUserRoleSelectionChange'
								},
								bind: {
									store: '{userRoleStorePeugeot}'
								}
							},
							{
								xtype: 'bcGridPanel',
								title: '',
								height: 200,
								flex: 1,
								style: {
									border: '1px solid LightGray'
								},
								hidden: true,
								bind: {
									store: '{districtGridStoreCitroen}',
									hidden: '{citroenDistrictGridHidden}',
									selection: '{districtSelectionCitroen}'
								},
								tbar: [
									PSAFS.component.Button.createButtonNew({
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
										text: undefined,
										handler: 'onNewCitroenDistrict',
										highlight: true
									}),
									PSAFS.component.Button.createButtonDelete({
										text: undefined,
										modeBehavior: undefined,
										handler: 'onRemoveDistrictCitroen',
										disabled: true,
										bind: {
											disabled: '{removeCitroenDistrictDisabled}'
										}
									})
								],
								columns: function () {
									var metaData = PSAFS.modelGen.admin.UserSalesAreaOTOModel.metadata,
										getCol = BC.utils.ClassicGridUtils.getColumnByType;

									return [
										getCol({
											text: PSAFS.i18n.text.common.field.label.SALESAREA,
											flex: 1,
											metadata: metaData.salesArea,
											renderer: function (value) {
												return value.text
											}
										})
									]
								}
							}
						]
					},
					{
						xtype: 'fieldset',
						margin: '5 0 0 5',
						flex: 1,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						title: PSAFS.i18n.keys.common.field.label.MANDANT.de_DE_D,
						defaults: {
							labelWidth: 145,
							style: 'text-overflow: ellipsis; overflow: hidden;',
							tooltip: true
						},
						items: [
							{
								xtype: 'psafsFormDisplayField',
								fieldLabel: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
								name: 'ssoUserIdentD'
							},
							{
								xtype: 'psafsFormDisplayField',
								fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
								name: 'dealerNameAndNumberD'
							},
							{
								xtype: 'psafsFormDisplayField',
								fieldLabel: PSAFS.i18n.text.admin.user.field.label.CUSTOMERNAMEANDNUMBER,
								name: 'customerNameAndNumberD'
							},
							{
								xtype: 'bcKeyValueCombo',
								enumName: PSAFS.EnumMetadata.system.UserRole.systemName,
								queryMode: 'local',
								fieldLabel: PSAFS.i18n.text.admin.user.field.label.DSUSERROLE,
								defaultBindProperty: 'selection',
								name: 'userRoleD',
								tooltip: null,
								listeners: {
									change: 'onDsUserRoleSelectionChange'
								},
								bind: {
									store: '{userRoleStoreDs}'
								}
							},
							{
								xtype: 'bcGridPanel',
								title: '',
								height: 200,
								flex: 1,
								style: {
									border: '1px solid LightGray'
								},
								hidden: true,
								bind: {
									store: '{districtGridStoreDs}',
									hidden: '{dsDistrictGridHidden}',
									selection: '{districtSelectionDs}'
								},
								tbar: [
									PSAFS.component.Button.createButtonNew({
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
										text: undefined,
										handler: 'onNewDsDistrict',
										highlight: true
									}),
									PSAFS.component.Button.createButtonDelete({
										text: undefined,
										modeBehavior: undefined,
										handler: 'onRemoveDistrictDs',
										disabled: true,
										bind: {
											disabled: '{removeDsDistrictDisabled}'
										}
									})
								],
								columns: function () {
									var metaData = PSAFS.modelGen.admin.UserSalesAreaOTOModel.metadata,
										getCol = BC.utils.ClassicGridUtils.getColumnByType;

									return [
										getCol({
											text: PSAFS.i18n.text.common.field.label.SALESAREA,
											flex: 1,
											metadata: metaData.salesArea,
											renderer: function (value) {
												value = value || {};
												return value.text
											}
										})
									]
								}
							}
						]
					}
				]
			}
		]
	}
});
