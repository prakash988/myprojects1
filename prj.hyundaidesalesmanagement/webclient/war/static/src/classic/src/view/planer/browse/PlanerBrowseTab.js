/**
 *  planer browse tab view
 *
 * @author vladislav.kostka
 * @since 29.01.2019
 */

Ext.define('HDSM.view.planer.browse.PlanerBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmPlanerBrowseTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'HDSM.modelGen.planer.lwplaner.browse.LwPlanerBrowseViewOTOModel'
	],

	title: null,

	layout: 'fit',

	bodyPadding: '0 0 0 7',

	config: {
		detailTabConfig: null,
		planerType: null
	},

	initComponent: function () {
		this.callParent(arguments);
	},

	bbar: [
		'->',
		{
			width: 150,
			iconCls: 'icon-button-report',
			reference: 'reportJahresButton',
			menu: [],
			bind: {
				behavior: '{reportButtonBehavior}',
				text: '{reportJahresButtonLabel}',
			}
		},
		{
			//width: 135,
			iconCls: 'icon-button-report',
			reference: 'reportButton',
			menu: [],
			bind: {
				behavior: '{reportButtonBehavior}',
				text: '{reportButtonLabel}',
			}
		},
		{
			xtype: 'tbseparator',
			bind: {
				// hide separator if report button is not visible
				behavior: '{reportButtonBehavior}'
			}
		},
		BC.component.Button.createButtonDetail({
			handler: 'onOpenDetail',
			disabled: true,
			modeBehavior: undefined,
			bind: {
				disabled: '{!currentRecord}'
			}
		}),
		'-'
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			reference: 'PlanerBrowseGrid',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{currentRecord}',
				gridConfig: '{gridConfigCode}',
			},
			exportConfig: {
				/* LPTASK vladi 08.03.2019 13:06 refactoring needed - the LW model is used also for VFW!!! */
				permissionFieldName: HDSM.modelGen.planer.lwplaner.browse.LwPlanerBrowseViewOTOModel.metadata.planerListExportPermissionLevel.name
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onOpenDetail',
			},
			columns: function () {
				const parent = this.findParentByType('hdsmPlanerBrowseTab');
				if (parent) {
					return parent.planerGridColumns();
				}
			}
		}
	],

	planerGridColumns: function () {
		// !!! Fields are filled in extended objects !!!
		return []
	}

});