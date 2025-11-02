/**
 * User browse tab
 *
 * @author adam.dressler
 * @since 15.12.2017
 */
Ext.define('PSAFS.view.admin.user.UserBrowseTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsUserBrowseTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.UserBrowseViewOTOModel',
		'PSAFS.modelGen.admin.UserItemOTOModel',
		'PSAFS.view.admin.user.UserBrowseTabController',
		'PSAFS.view.admin.user.UserBrowseTabViewModel',
		'PSAFS.view.admin.user.UserDetailDialog'
	],

	uses: [
		'PSAFS.view.admin.user.UserDetailDialog'
	],

	viewModel: { type: 'psafsUserBrowseTabViewModel' },
	controller: 'psafsUserBrowseTabController',

	itemId: 'userBrowseTabWidget',

	listeners: {
		render: 'onRender'
	},

	lazyItems: [
		{ xtype: "psafsUserDetailDialog", lazyConfigName: 'userDetailDialog' }
	],

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	title: PSAFS.i18n.text.admin.title.USERS,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{userGridStore}',
				selection: '{selectedUserRecord}',
				gridConfig: '{gridConfigCode}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.UserBrowseViewOTOModel.metadata.userListExportPermissionLevel.name
			},
			pagingConfig: {
				buttons: [
					// BC.component.Button.createButtonNew({
					// 	handler: 'onBtnNew',
					// 	modeBehavior: undefined,
					// 	disabled: true,
					// 	// bind: {
					// 	// 	disabled: '{userCreateBehavior.disabled}'
					// 	// }
					// }),
					BC.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						disabled: true,
						modeBehavior: undefined,
						bind: {
							disabled: '{!editButtonBehavior.disabled}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			columns: function () {
				const metaData = PSAFS.modelGen.admin.UserItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.ISACTIVE,
						metadata: metaData.active,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.FIRSTNAME,
						metadata: metaData.firstName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.LASTNAME,
						metadata: metaData.lastName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.USER_ROLES,
						metadata: metaData.userRoles,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.LOGINNAME,
						metadata: metaData.loginName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.EXTERNALUSERIDENT,
						metadata: metaData.externalUserIdent,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.EMAIL,
						metadata: metaData.email,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.CONFIDENTIALDATAACCESSIBLE,
						metadata: metaData.confidentialDataAccessible,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
					})
				]
			}
		}
	]
});