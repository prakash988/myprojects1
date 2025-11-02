/**
 * ContactDocumentsSubTab
 *
 * @author Sreeraj Rajappan
 * @since 02-01-2018
 */
Ext.define('PSAFS.view.contact.document.ContactDocumentsSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsContactDocumentsSubTab',

	requires: [
		'BC.component.grid.GridPanel',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.grid.column.RowNumberer',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.DataDocumentItemOTOModel',
		'PSAFS.view.contact.document.ContactDocumentDetailDialog',
		'PSAFS.view.contact.document.ContactDocumentsSubTabController',
		'PSAFS.view.contact.document.ContactDocumentsSubTabViewModel'
	],

	controller: 'psafsContactDocumentsSubTabController',
	viewModel: { type: 'psafsContactDocumentsSubTabViewModel' },

	title: PSAFS.i18n.text.document.title.DOCUMENT,

	modeHolder: true,
	bind: {
		mode: '{contactDetailTabMode}'
	},

	lazyItems: [{
		xtype: 'psafsContactDocumentDetailDialog',
		lazyConfigName: 'documentDialog'
	}],

	listeners: {
		render: 'onRender'
	},

	layout: 'fit',

	items: [
		{
			xtype: 'bcGridPanel',
			bind: {
				store: '{contactDocumentGridStore}',
				selection: '{selectedRecord}'
			},
			tbar: [
				PSAFS.component.Button.createButtonNew({
					handler: 'onNew',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
				}),
				PSAFS.component.Button.createButtonDelete({
					handler: 'onDelete',
					modeBehavior: null,
					behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
					bind: {
						behavior: '{deleteBtnBehavior}'
					}
				}),
				PSAFS.component.Button.createButtonEdit({
					handler: 'onEdit',
					modeBehavior: null,
					behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
					bind: {
						behavior: '{editBtnBehavior}'
					}
				}),
				PSAFS.component.Button.createButtonDetail({
					handler: 'onDetail',
					modeBehavior: null,
					behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
					bind: {
						behavior: '{detailBtnBehavior}'
					}
				}),
				PSAFS.component.Button.createButtonDetail({
					tooltip: BC.i18n.text.common.tip.up.TEXT,
					text: '',
					iconCls: 'fa fa-arrow-up',
					scope: this,
					modeBehavior: null,
					behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
					bind: {
						behavior: '{arrowBtnBehavior}'
					},
					handler: function (c) {
						c.up('bcGridPanel').fireEvent('move', c.up('bcGridPanel'), true);
					}
				}),
				PSAFS.component.Button.createButtonDetail({
					tooltip: BC.i18n.text.common.tip.up.TEXT,
					text: '',
					iconCls: 'fa fa-arrow-down',
					scope: this,
					modeBehavior: null,
					behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
					bind: {
						behavior: '{arrowBtnBehavior}'
					},
					handler: function (c) {
						c.up('bcGridPanel').fireEvent('move', c.up('bcGridPanel'), false);
					}
				})
			],
			listeners: {
				itemdblclick: 'onDetail',
				move: 'onGridRowMove'
			},
			columns: function () {

				var getCol = BC.utils.ClassicGridUtils.getColumnByType,
					fContactDocumentItemOTO = PSAFS.modelGen.common.DataDocumentItemOTOModel.metadata;

				return [
					{
						xtype: 'rownumberer'
					},
					getCol({
						text: PSAFS.i18n.text.document.field.label.KEYWORD,
						metadata: fContactDocumentItemOTO.keyword,
						cellTooltip: true,
						width: 200
					}),
					getCol({
						text: PSAFS.i18n.text.document.field.label.DESCRIPTION,
						metadata: fContactDocumentItemOTO.description,
						cellTooltip: true,
						width: 400
					}),
					getCol({
						text: PSAFS.i18n.text.document.field.label.DOCUMENT,
						metadata: fContactDocumentItemOTO.document,
						width: 300,
						renderer: 'documentColumnRenderer'
					})
				];
			}
		}
	]
});