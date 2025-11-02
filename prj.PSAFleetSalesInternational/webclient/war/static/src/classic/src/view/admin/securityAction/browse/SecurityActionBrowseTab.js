/**
 * Security Action browse tab
 *
 * @author ilja.meleskevic
 * @since 20/07/2023
 */
Ext.define('PSAFS.view.admin.securityAction.browse.SecurityActionBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsSecurityActionBrowseTab',
	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'PSAFS.component.Button',
		'PSAFS.component.grid.plugin.GridToolboxPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.system.SecurityActionBrowseViewOTOModel',
		'PSAFS.modelGen.system.SecurityActionItemOTOModel',
		'PSAFS.view.admin.securityAction.browse.SecurityActionBrowseTabController',
		'PSAFS.view.admin.securityAction.browse.SecurityActionBrowseTabViewModel'
	],

	viewModel: { type: 'psafsSecurityActionBrowseTabViewModel' },
	controller: 'psafsSecurityActionBrowseTabController',

	title: PSAFS.i18n.text.admin.securityAction.browse.SecurityActionBrowseTab.TITLE,

	items: [{
		xtype: 'bcBrowseGridPanel',
		gridConfig: 'later',
		bind: {
			store: '{gridStore}',
			gridConfig: '{gridConfig}'
		},
		flex: 1,
		listeners: {
			beforegridreconfigure: 'beforeSecurityActionGridReconfigure',
			itemdblclick: 'onDetailClick',
		},
		exportConfig: {
			permissionFieldName: PSAFS.modelGen.system.SecurityActionBrowseViewOTOModel.metadata.securityActionListExportPermissionLevel.name
		},

		pagingConfig: {
			buttons: [
				PSAFS.component.Button.createButtonNew({
					handler: 'onNewClick',
					disabled: true,
					bind: {
						permissionLevel: '{securityActionCreationPermissionLevel}'
					}
				}),
				PSAFS.component.Button.createButtonDetail({
					handler: 'onDetailClick',
					bind: {
						disabled: '{!selectedRecord}'
					}
				})
			],
			prependButtons: true,
		},

		plugins: [
			{
				ptype: 'psafsGridToolboxPlugin',
				tools: [
					'-',  //toolbox-separator
					{
						xtype: 'container',  //PDA: Container is here to prevent the toolBar to add "default button UI" to the comboBox (the combobox will be without its trigger)
						items: [
							{
								xtype: 'bcKeyValueCombo',
								fieldLabel: PSAFS.i18n.text.view.admin.securityAction.browse.SecurityActionBrowseTab.grid.combobox.version.LABEL,
								forceSelection: true,
								editable: false,
								width: 200,
								fieldStyle: {
									backgroundColor: 'white'
								},
								defaultBindProperty: 'selection',
								listeners: {
									select: 'onAppVersionSelect'
								},
								bind: {
									store: '{appVersionStore}',
									selection: '{applicationVersion}'
								},
							}
						]
					}

				]
			}
		],

		enableLocking: true,
		enableColumnMove: false,
		border: true,
		columns: function () {
			const metadata = PSAFS.modelGen.system.SecurityActionItemOTOModel.metadata,
				getCol = BC.utils.ClassicGridUtils.getColumnByType;

			return [
				getCol({
					text: PSAFS.i18n.text.securityAction.SecurityActionBrowseTab.column.SECURITY_ACTION_NAME,
					tooltip: PSAFS.i18n.text.securityAction.SecurityActionBrowseTab.column.securityActionName.TOOLTIP,
					metadata: metadata.securityActionName,
					cellTooltip: true,
					locked: true,

				})
			]
		} // columns end
	}  // browseGrid end

	]
});