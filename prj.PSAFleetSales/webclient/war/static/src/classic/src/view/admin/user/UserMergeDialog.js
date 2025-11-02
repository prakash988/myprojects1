/**
 * User merge dialog
 *
 * @author adam.dressler
 * @since 18.12.2017
 */
Ext.define('PSAFS.view.admin.user.UserMergeDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsUserMergeDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.i18n',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.UserDetailOTOModel'
	],

	title: PSAFS.i18n.text.admin.user.title.MERGEUSERS,
	width: 740,

	layout: 'fit',

	constrain: true,
	modal: true,

	bbar: [
		'->',
		PSAFS.component.Button.createButtonSave({
			handler: 'onSaveMergeUsers',
			text: PSAFS.i18n.text.admin.user.btn.label.MERGE,
			bind: {
				disabled: '{!mergeSource}'
			}
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onCancelMergeUsers'
		})
	],

	items: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		bodyPadding: 0,
		requiredFieldMarker: null,
		trackResetOnLoad: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.user.field.label.SOURCEUSERNAME,
				hideTrigger: true,
				labelWidth: 120,
				bind: {
					store: '{userListComboStore}',
					selection: '{mergeSource}'
				},
				listeners: {
					select: 'onUserSelect',
					expand: function (combo) {
						combo.getStore().reload();
					}
				}
			},
			{
				xtype: 'container',
				padding: '5, 0, 0, 0',
				flex: 1,
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'fieldset',
						flex: 1,
						title: PSAFS.i18n.text.admin.user.field.label.SOURCEUSERDATA,
						cls: 'user-merge-fieldset',
						style: 'margin-right:3px; padding-right: 0px !important;',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'bcFormPanel',
								requiredFieldMarker: null,
								bodyPadding: 0,
								bindToRecord: 'sourceUserData',
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								defaults: {
									xtype: 'bcDisplayField',
									style: 'text-overflow: ellipsis; overflow: hidden; color: darkgreen!important;',
									fieldStyle: 'color: darkred!important;'
								},
								items: [
									{
										fieldLabel: PSAFS.i18n.text.common.field.label.FIRSTNAME,
										metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.firstName
									},
									{
										fieldLabel: PSAFS.i18n.text.common.field.label.LASTNAME,
										metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.lastName
									},
									{
										fieldLabel: PSAFS.i18n.text.admin.user.field.label.LOGINNAME,
										metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.loginName
									},
									{
										fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
										metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.email,
										style: 'margin-bottom:0px'
									},
									{
										xtype: 'fieldset',
										flex: 1,
										width: 320,
										title: PSAFS.i18n.keys.common.field.label.MANDANT.de_DE_P,
										cls: 'user-merge-fieldset-nested',
										defaults: {
											xtype: 'bcDisplayField',
											labelWidth: 140,
											width: 310,
											style: 'text-overflow: ellipsis; overflow: hidden; color: darkred!important;',
											fieldStyle: 'color: darkred!important;',
											tooltip: true
										},
										items: [
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
												name: 'ssoUserIdentP'
											},
											{
												fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
												name: 'dealerNameAndNumberP'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.CUSTOMERNAMEANDNUMBER,
												name: 'customerNameAndNumberP'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.PEUGEOTUSERROLE,
												name: 'userRoleP'
											},
											{
												fieldLabel: PSAFS.i18n.text.common.field.label.SALESAREA,
												name: 'salesAreaP'
											}
										]
									},
									{
										xtype: 'fieldset',
										flex: 1,
										width: 320,
										title: PSAFS.i18n.keys.common.field.label.MANDANT.de_DE_C,
										cls: 'user-merge-fieldset-nested',
										defaults: {
											xtype: 'bcDisplayField',
											labelWidth: 140,
											width: 310,
											style: 'text-overflow: ellipsis; overflow: hidden; color: darkred!important;',
											fieldStyle: 'color: darkred!important;',
											tooltip: true
										},
										items: [
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
												name: 'ssoUserIdentC'
											},
											{
												fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
												name: 'dealerNameAndNumberC'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.CUSTOMERNAMEANDNUMBER,
												name: 'customerNameAndNumberC'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.CITROENUSERROLE,
												name: 'userRoleC'
											},
											{
												fieldLabel: PSAFS.i18n.text.common.field.label.SALESAREA,
												name: 'salesAreaC'
											}
										]
									},
									{
										xtype: 'fieldset',
										flex: 1,
										width: 320,
										title: PSAFS.i18n.keys.common.field.label.MANDANT.de_DE_D,
										cls: 'user-merge-fieldset-nested',
										defaults: {
											xtype: 'bcDisplayField',
											labelWidth: 140,
											width: 310,
											style: 'text-overflow: ellipsis; overflow: hidden; color: darkred!important;',
											fieldStyle: 'color: darkred!important;',
											tooltip: true
										},
										items: [
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
												name: 'ssoUserIdentD'
											},
											{
												fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
												name: 'dealerNameAndNumberD'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.CUSTOMERNAMEANDNUMBER,
												name: 'customerNameAndNumberD'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.DSUSERROLE,
												name: 'userRoleD'
											},
											{
												fieldLabel: PSAFS.i18n.text.common.field.label.SALESAREA,
												name: 'salesAreaD'
											}
										]
									}
								]
							}
						]
					},
					{
						xtype: 'fieldset',
						flex: 1,
						title: PSAFS.i18n.text.admin.user.field.label.TARGETUSERDATA,
						cls: 'user-merge-fieldset-right',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'bcFormPanel',
								requiredFieldMarker: null,
								bindToRecord: 'userDetailRecord',
								bodyPadding: 0,
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								defaults: {
									xtype: 'bcDisplayField',
									style: 'text-overflow: ellipsis; overflow: hidden; color: darkgreen!important;',
									fieldStyle: 'color: darkgreen!important;'
								},
								items: [
									{
										xtype: 'bcDisplayField',
										fieldLabel: PSAFS.i18n.text.common.field.label.FIRSTNAME,
										metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.firstName
									},
									{
										xtype: 'bcDisplayField',
										fieldLabel: PSAFS.i18n.text.common.field.label.LASTNAME,
										metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.lastName
									},
									{
										xtype: 'bcDisplayField',
										fieldLabel: PSAFS.i18n.text.admin.user.field.label.LOGINNAME,
										metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.loginName
									},
									{
										xtype: 'bcDisplayField',
										fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
										metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.email,
										style: 'margin-bottom:0px'
									},
									{
										xtype: 'fieldset',
										width: 320,
										flex: 1,
										title: PSAFS.i18n.keys.common.field.label.MANDANT.de_DE_P,
										cls: 'user-merge-fieldset-nested-right',
										defaults: {
											xtype: 'bcDisplayField',
											labelWidth: 140,
											width: 310,
											style: 'text-overflow: ellipsis; overflow: hidden; color: darkgreen!important;',
											fieldStyle: 'color: darkgreen!important;',
											tooltip: true
										},
										items: [
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
												name: 'ssoUserIdentP'
											},
											{
												fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
												name: 'dealerNameAndNumberP'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.CUSTOMERNAMEANDNUMBER,
												name: 'customerNameAndNumberP'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.PEUGEOTUSERROLE,
												name: 'userRolePeugeot'
											},
											{
												fieldLabel: PSAFS.i18n.text.common.field.label.SALESAREA,
												name: 'salesAreaP'
											}
										]
									},
									{
										xtype: 'fieldset',
										width: 320,
										flex: 1,
										title: PSAFS.i18n.keys.common.field.label.MANDANT.de_DE_C,
										cls: 'user-merge-fieldset-nested-right',
										defaults: {
											xtype: 'bcDisplayField',
											labelWidth: 140,
											width: 310,
											style: 'text-overflow: ellipsis; overflow: hidden; color: darkgreen!important;',
											fieldStyle: 'color: darkgreen!important;',
											tooltip: true
										},
										items: [
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
												name: 'ssoUserIdentC'
											},
											{
												fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
												name: 'dealerNameAndNumberC'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.CUSTOMERNAMEANDNUMBER,
												name: 'customerNameAndNumberC'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.CITROENUSERROLE,
												name: 'userRoleCitroen'
											},
											{
												fieldLabel: PSAFS.i18n.text.common.field.label.SALESAREA,
												name: 'salesAreaC'
											}
										]
									},
									{
										xtype: 'fieldset',
										width: 320,
										flex: 1,
										title: PSAFS.i18n.keys.common.field.label.MANDANT.de_DE_D,
										cls: 'user-merge-fieldset-nested-right',
										defaults: {
											xtype: 'bcDisplayField',
											labelWidth: 140,
											width: 310,
											style: 'text-overflow: ellipsis; overflow: hidden; color: darkgreen!important;',
											fieldStyle: 'color: darkgreen!important;',
											tooltip: true
										},
										items: [
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
												name: 'ssoUserIdentD'
											},
											{
												fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
												name: 'dealerNameAndNumberD'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.CUSTOMERNAMEANDNUMBER,
												name: 'customerNameAndNumberD'
											},
											{
												fieldLabel: PSAFS.i18n.text.admin.user.field.label.DSUSERROLE,
												name: 'userRoleDs'
											},
											{
												fieldLabel: PSAFS.i18n.text.common.field.label.SALESAREA,
												name: 'salesAreaD'
											}
										]
									}
								]
							}
						]
					}
				]
			}
		]
	}
});
