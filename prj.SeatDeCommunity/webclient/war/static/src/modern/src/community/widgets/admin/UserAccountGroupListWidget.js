/**
 * UserAccountGroupList Widget
 *
 * @author simon.kohout
 * @since 03.12.2019
 */
Ext.define('SDSC.community.widgets.admin.UserAccountGroupListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscUserAccountGroupListWidget',

	requires: [
		'BC.Button',
		'BC.component.DialogWindow',
		'BC.field.KeyValueCombo',
		'BC.form.FormPanel',
		'BC.grid.Grid',
		'BC.utils.ComponentConstants',
		'Ext.grid.column.Date',
		'Ext.layout.HBox',
		'Ext.menu.Menu',
		'SDSC.i18n',
		'SDSC.modelGen.admin.UserAccountGroupItemOTOModel'
	],

	viewModel: { type: 'sdscUserAccountGroupListWidgetViewModel' },
	controller: /*  */ 'sdscUserAccountGroupListWidgetController',

	title: SDSC.i18n.text.UBERSICHT_KONTOVERLINKUNGEN,

	listeners: {
		refresh: 'onRefresh'
	},

	getUserAccountGroupCreationDialogDialog: function () {
		if (!this.userAccountGroupCreationDialogDialog || this.userAccountGroupCreationDialogDialog.isDestroyed) {
			this.userAccountGroupCreationDialogDialog = this.add({
				xtype: 'bcDialogWindow',
				width: 400,
				title: SDSC.i18n.text.KONTOVERLINKUNG_HINZUFUGEN,
				items: [{
					xtype: 'bcFormPanel',
					buttons: [
						BC.Button.createButtonSave({
							formBind: true,
							ui: 'action round',
							margin: '0 10 0 0',
							handler: function (cmp) {
								this.lookupController().onUserGroupAccountCreation(cmp);
							}
						}),
						BC.Button.createButtonCancel({
							ui: 'grey round',
							handler: function () {
								this.up('bcDialogWindow').destroy();
							}
						})
					],

					items: [
						{
							xtype: 'container',
							defaults: {
								xtype: 'bcKeyValueCombo',
								minChars: 3,
								//margin: 18,
								queryParam: 'searchPattern',
								forceSelection: true,
								labelAlign: 'top',
								required: true,
								allowBlank: false,
								flex: 1,
							},
							items: [
								{
									label: SDSC.i18n.text.VERLINKUNG_VON__INAKTIVEM_KONTO_,
									bind: {
										store: '{inactiveSalesmanStore}',
										selection: '{slaveSalesman}'
									}
								},
								{
									label: SDSC.i18n.text.VERLINKUNG_ZU__AKTIVEM_KONTO_,
									bind: {
										store: '{activeSalesmanStore}',
										selection: '{masterSalesman}'
									}
								}
							]
						}
					]
				}
				]
			});
		}
		return this.userAccountGroupCreationDialogDialog;


	},

	tools: [
		{
			type: 'ellipsis-h',
			bind: {
				permissionLevel: '{userAccountGroupListExportPermissionLevel}'
			},

			/**
			 * @param {SDSC.community.widgets.admin.UserAccountGroupListWidget | Ext.Container} widget
			 * @param {Ext.Tool} tool
			 */
			handler: function (widget, tool) {
				if (!tool.toolMenu) {
					tool.toolMenu = widget.add({
						xtype: 'menu',
						items: [{
							text: SDSC.i18n.text.DATENEXPORT,
							cls: 'pop-up-menu-button',
							iconCls: 'x-far fa-file-excel',
							handler: function () {
								var grid = widget.down('bcGrid');
								grid.doExport();
							}
						}]
					});
				}
				tool.toolMenu.showBy(tool.element, 'tr-br?');
			}
		}
	],


	flex: { grow: 1 },

	items: [
		{
			xtype: 'container',
			cls: 'default-margin',
			layout: {
				type: 'hbox'
			},
			items: [
				{ flex: { grow: 1 } },
				{
					xtype: 'button',
					text: SDSC.i18n.text.KONTOVERLINKUNG_HINZUFUGEN,
					bind: {
						//permissionLevel: '{highlightCreationBehavior}'
					},
					ui: 'action round',
					handler: 'showUserAccountGroupDialog'
				}
			]
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'bcGrid',
			gridConfig: 'DEFAULT',
			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			ui: 'seasc-grid',
			minHeight: 100,
			bind: {
				store: '{userAccountGroupListStore}'
			},
			itemConfig: {
				viewModel: true
			},

			columns: function () {
				let m = SDSC.modelGen.admin.UserAccountGroupItemOTOModel.metadata;
				return [
					{
						text: SDSC.i18n.text.VERLINKUNG_ID,
						dataIndex: m.userAccountGroupNumber.name,
						width: 130
					},
					{
						text: SDSC.i18n.text.VERLINKUNG_VON,
						dataIndex: m.slaveUserName.name,
						flex: { grow: 1 },
						minWidth: 120
					},
					{
						text: SDSC.i18n.text.VERLINKUNG_ZU,
						dataIndex: m.masterUserName.name,
						flex: { grow: 1 },
						minWidth: 120
					},
					{
						text: SDSC.i18n.text.ERSTELLT_VON,
						dataIndex: m.createdByUserName.name,
						width: 120
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.KEY14,
						dataIndex: m.createdAt.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 140
					},
					{
						//text:SDSC.i18n.text.VERLINKUNG_BEARBEITEN
						width: 60,
						align: 'center',
						cell: {
							tools: [{
								type: 'delete',
								handler: 'onUserAccountGroupDelete',
								tooltip: SDSC.i18n.text.KEY29,
								bind: {
									permissionLevel: '{record.userAccountGroupDeletionPermissionLevel}'
								}
							}]
						},
						renderer: function () {
							return '';
						}
					},
				]
			}()
		}
	]
});
