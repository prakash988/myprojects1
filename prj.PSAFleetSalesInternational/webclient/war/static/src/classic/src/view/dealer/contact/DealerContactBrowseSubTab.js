/**
 * DealerContactBrowseSubTab
 *
 * @author Sreeraj Rajappan
 * @since 18-12-2017
 */
Ext.define('PSAFS.view.dealer.contact.DealerContactBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsDealerContactBrowseSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Separator',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactBrowseViewOTOModel',
		'PSAFS.view.common.component.contact.ContactRowExpanderPlugin',
		'PSAFS.view.common.contact.ContactGridColumnUtils',
		'PSAFS.view.dealer.contact.DealerContactBrowseSubTabController',
		'PSAFS.view.dealer.contact.DealerContactBrowseSubTabViewModel'
	],

	uses: [
		'PSAFS.view.common.contact.NewContactDialog',
		'PSAFS.view.contact.ContactDetailTab'
	],

	controller: 'psafsDealerContactBrowseSubTabController',
	viewModel: {
		type: 'psafsDealerContactBrowseSubTabViewModel'
	},

	lazyItems: [{
		xtype: 'psafsNewContactDialog',
		lazyConfigName: 'newContactDialog'
	}],

	getContactDetailTabConfig: function () {
		return { xtype: 'psafsContactDetailTab' };
	},

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	title: PSAFS.i18n.text.contact.title.CONTACTS,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonEdit({
						handler: 'onEdit',
						behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
						bind: {
							behavior: '{editButtonBehavior}'
						}
					}),
					BC.component.Button.createButtonNew({
						handler: 'onCreatePlannedContact',
						text: PSAFS.i18n.text.contact.btn.CREATEPLANNEDCONTACT,
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						bind: {
							behavior: '{createBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonNew({
						handler: 'onCreateClosedContact',
						iconCls: 'fa fa-check',
						text: PSAFS.i18n.text.contact.btn.CREATECLOSEDCONTACT,
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						bind: {
							behavior: '{createBtnBehavior}'
						}
					}),
					BC.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.contact.ContactBrowseViewOTOModel.metadata.contactListExportPermissionLevel.name
			},
			plugins: [PSAFS.view.common.component.contact.ContactRowExpanderPlugin.getContactRowExpanderPlugin()],
			columns: PSAFS.view.common.contact.ContactGridColumnUtils.getAllColumns()
		}
	]
});