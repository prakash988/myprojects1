/**
 * UserList Widget
 *
 * @author petr.darbujan
 * @since 05.03.2019
 */
Ext.define('SDSC.community.widgets.participation.UserListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscUserListWidget',

	requires: [
		'BC.grid.Grid',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'Ext.grid.column.Date',
		'Ext.menu.Menu',
		'SDSC.i18n',
		'SDSC.modelGen.participation.UserItemOTOModel'
	],

	viewModel: { type: 'sdscUserListWidgetViewModel' },
	controller: /*  */ 'sdscUserListWidgetController',

	title: SDSC.i18n.text.ALLE_TEILNEHMER,

	listeners: {
		refresh: 'onRefresh'
	},

	tools: [
		{
			type: 'ellipsis-h',
			bind: {
				permissionLevel: '{userListExportPermissionLevel}'
			},
			/**
			 * @param {SDSC.community.widgets.participation.UserListWidget | Ext.Container} widget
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
			xtype: 'bcGrid',
			gridConfig: 'DEFAULT',
			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			ui: 'seasc-grid',
			bind: {
				store: '{userListStore}'
			},
			minHeight: 100,

			columns: function () {
				var m = SDSC.modelGen.participation.UserItemOTOModel.metadata;
				return [
					{
						text: SDSC.i18n.text.KEY127,
						dataIndex: m.userState.name,
						renderer: BC.utils.CommonUtils.keyValueItemRenderer(),
						width: 130
					},
					{
						text: SDSC.i18n.text.VERKAUFERNAME,
						dataIndex: m.displayName.name,
						flex: { grow: 1 },
						minWidth: 100
					},
					{
						text: SDSC.i18n.text.VERKAUFER_NR_,
						dataIndex: m.seatSalesmanNumber.name,
						width: 120
					},
					{
						text: SDSC.i18n.text.HANDLER_NR_,
						dataIndex: m.dealerNumber.name,
						width: 120
					},
					{
						text: SDSC.i18n.text.REGION,
						dataIndex: m.region.name,
						flex: { grow: 1 },
						minWidth: 80
					},
					{
						text: SDSC.i18n.text.GEBIET,
						dataIndex: m.district.name,
						width: 80
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.GEMELDET,
						dataIndex: m.registrationDate.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 110
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.LETZTER_LOGIN,
						dataIndex: m.lastLoginDate.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 110
					}
				]
			}()
		}
	]
});