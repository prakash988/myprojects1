/**
 * ContactProtocolSubTab
 *
 * @author Sreeraj Rajappan
 * @since 15-02-2018
 */
Ext.define('PSAFS.view.contact.protocol.ContactProtocolListSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsContactProtocolListSubTab',

	requires: [
		'BC.component.grid.GridPanel',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.grid.column.RowNumberer',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactProtocolItemOTOModel',
		'PSAFS.view.contact.protocol.ContactProtocolDialog',
		'PSAFS.view.contact.protocol.ContactProtocolListSubTabController',
		'PSAFS.view.contact.protocol.ContactProtocolListSubTabViewModel'
	],

	controller: 'psafsContactProtocolListSubTabController',
	viewModel: { type: 'psafsContactProtocolListSubTabViewModel' },

	title: PSAFS.i18n.text.contact.planned.protocolsubview.TITLE,

	modeHolder: true,
	bind: {
		mode: '{contactDetailTabMode}'
	},

	lazyItems: [{
		xtype: 'psafsContactProtocolDialog',
		lazyConfigName: 'contactProtocolDialog'
	}],

	listeners: {
		render: 'onRender'
	},

	layout: 'fit',

	items: [
		{
			xtype: 'bcGridPanel',
			sortable: false,
			layout: 'fit',
			bind: {
				store: '{contactProtocolGridStore}',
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
						behavior: '{deleteBntBehavior}'
					}
				}),
				PSAFS.component.Button.createButtonEdit({
					handler: 'onEdit',
					modeBehavior: null,
					behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
					bind: {
						behavior: '{editBntBehavior}'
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
						behavior: '{arrowBntBehavior}'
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
					behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
					bind: {
						behavior: '{arrowBntBehavior}'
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
					fContactProtocolItemOTO = PSAFS.modelGen.contact.ContactProtocolItemOTOModel.metadata;

				return [
					{
						xtype: 'rownumberer'
					},
					getCol({
						text: PSAFS.i18n.text.contact.protocol.field.label.KEYWORD,
						metadata: fContactProtocolItemOTO.keyword,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.contact.protocol.field.label.DESCRIPTION,
						metadata: fContactProtocolItemOTO.description,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.contact.protocol.field.label.DECISION,
						metadata: fContactProtocolItemOTO.decision,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.contact.protocol.field.label.RESPONSIBILITY,
						metadata: fContactProtocolItemOTO.responsibility,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.contact.protocol.field.label.DEADLINE,
						metadata: fContactProtocolItemOTO.deadline,
						cellTooltip: true
					})
				];
			}
		}
	]
});