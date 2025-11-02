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
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.UserBrowseViewOTOModel',
		'PSAFS.modelGen.admin.UserItemOTOModel',
		'PSAFS.view.admin.user.DistrictDialog',
		'PSAFS.view.admin.user.NewUserDialog',
		'PSAFS.view.admin.user.PasswordDialog',
		'PSAFS.view.admin.user.UserBrowseTabController',
		'PSAFS.view.admin.user.UserBrowseTabViewModel',
		'PSAFS.view.admin.user.UserDetailDialog',
		'PSAFS.view.admin.user.UserMergeDialog'
	],

	uses: [
		'PSAFS.view.admin.user.UserDetailDialog'
	],

	viewModel: { type: 'psafsUserBrowseTabViewModel' },
	controller: 'psafsUserBrowseTabController',

	listeners: {
		render: 'onRender'
	},

	lazyItems: [
		{ xtype: "psafsUserDetailDialog", lazyConfigName: 'userDetailDialog' },
		{ xtype: "psafsPasswordDialog", lazyConfigName: 'passwordDialog' },
		{ xtype: "psafsDistrictDialog", lazyConfigName: 'districtDialog' },
		{ xtype: 'psafsUserMergeDialog', lazyConfigName: 'userMergeDialog' },
		{ xtype: 'psafsNewUserDialog', lazyConfigName: 'newUserDialog' }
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
					BC.component.Button.createButtonNew({
						handler: 'onBtnNew',
						modeBehavior: undefined,
						disabled: true,
						bind: {
							disabled: '{userCreateBehavior.disabled}'
						}
					}),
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
				var metaData = PSAFS.modelGen.admin.UserItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType,
					userRoleFilterConfig = {
						xtype: 'bcKeyValueCombo',
						addEmptyValue: true,
						store: {
							type: 'bcKeyValueStore',
							url: 'admin/readVisibleUserRole.json',
							proxy: {
								extraParams: {
									enumName: metaData.peugeotUserRole.dataType
								}
							}
						}
					};

				return [
					getCol({
						text: PSAFS.i18n.text.common.field.label.FIRSTNAME,
						metadata: metaData.firstName
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.LASTNAME,
						metadata: metaData.lastName
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.EMAIL,
						metadata: metaData.email
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.LOGINNAME,
						metadata: metaData.loginName
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.PEUGEOTUSERROLE,
						metadata: metaData.peugeotUserRole,
						filter: userRoleFilterConfig
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.PEUGEOTSALESAREAS,
						metadata: metaData.peugeotSalesAreas
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.PEUGEOTEXTERNALUSERIDENT,
						metadata: metaData.peugeotExternalUserIdent
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.PEUGEOTDEALERNAME,
						metadata: metaData.peugeotDealerName
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.PEUGEOTDEALERNUMBER,
						metadata: metaData.peugeotDealerNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.PEUGEOTRRDINUMBER,
						metadata: metaData.peugeotRrdiNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.CITROENUSERROLE,
						metadata: metaData.citroenUserRole,
						filter: userRoleFilterConfig
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.CITROENSALESAREAS,
						metadata: metaData.citroenSalesAreas
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.CITROENEXTERNALUSERIDENT,
						metadata: metaData.citroenExternalUserIdent
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.CITROENDEALERNAME,
						metadata: metaData.citroenDealerName
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.CITROENDEALERNUMBER,
						metadata: metaData.citroenDealerNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.CITROENRRDINUMBER,
						metadata: metaData.citroenRrdiNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.DSUSER_ROLE,
						metadata: metaData.dsUserRole,
						filter: userRoleFilterConfig
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.DSSALESAREAS,
						metadata: metaData.dsSalesAreas
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.DSEXTERNALUSERIDENT,
						metadata: metaData.dsExternalUserIdent
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.DSRRDINUMBER,
						metadata: metaData.dsRrdiNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.DSDEALERNUMBER,
						metadata: metaData.dsDealerNumber
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.DSDEALERNAME,
						metadata: metaData.dsDealerName
					}),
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
					})
				]
			}
		}
	]
});
