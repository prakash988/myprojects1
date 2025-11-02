/**
 * HighlightList Widget
 *
 * @author petr.darbujan
 * @since 05.03.2019
 */
Ext.define('SDSC.community.widgets.highlight.HighlightListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscHighlightListWidget',

	requires: [
		'BC.field.KeyValueCombo',
		'BC.grid.Grid',
		'BC.utils.ComponentConstants',
		'Ext.grid.cell.Cell',
		'Ext.grid.column.Boolean',
		'Ext.grid.column.Date',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.community.highlight.HighlightItemOTOModel'
	],

	controller: /*  */ 'sdscHighlightListWidgetController',
	viewModel: { type: 'sdscHighlightListWidgetViewModel' },

	title: SDSC.i18n.text.HIGHLIGHTS_UBERSICHT,

	listeners: {
		refresh: 'onRefresh'
	},

	getHighlightDetailDialog: function () {
		if (!this.highlightDetailDialog || this.highlightDetailDialog.isDestroyed) {
			this.highlightDetailDialog = this.add({
				xtype: 'sdscHighlightDialog',
				listeners: {
					highlightChanged: 'onRefresh'
				}
			});
		}
		return this.highlightDetailDialog;
	},

	lazyItems: {
		highlightDetailDialog: {
			xtype: 'sdscHighlightDialog'
		}
	},

	items: [
		{
			xtype: 'container',
			cls: 'default-margin',
			layout: {
				type: 'vbox'
			},
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'hbox'
					},
					items: [
						{ flex: { grow: 1 } },
						{
							xtype: 'button',
							text: SDSC.i18n.text.NEUES_HIGHLIGHT_ERSTELLEN,
							bind: {
								permissionLevel: '{highlightCreationBehavior}'
							},
							ui: 'action round',
							handler: 'onNewHighlightClick'
						}
					]
				},
				{
					xtype: 'component',
					html: SDSC.i18n.text.AUSWAHL__ANZEIGE___GRUPPE,
					padding: '8 0'
				},
				{
					xtype: 'bcKeyValueCombo',
					width: 150,
					//margin: '0 10 0 0',
					forceSelection: true,
					addEmptyValue: true,
					editable: false,
					bind: {
						store: '{activeFilterStore}',
						value: '{activeFilterValue}'
					},
					listeners: {
						change: 'onActiveFilterChange'
					}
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
			ui: 'seasc-grid',
			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			bind: {
				store: '{highlightListStore}',
				selection: '{selectedHighlight}'
			},

			minHeight: 100,

			listeners: {
				childtap: 'onHighlightClick'
			},

			columns: function () {
				var m = SDSC.modelGen.community.highlight.HighlightItemOTOModel.metadata;
				return [
					{
						text: SDSC.i18n.text.KEY126,
						dataIndex: m.title.name,
						flex: { grow: 1 }
					},
					{
						text: SDSC.i18n.text.KEY137,
						dataIndex: m.text.name,
						sortable: false,
						cell: {
							encodeHtml: false
						},
						flex: { grow: 2 }
					},
					{
						text: SDSC.i18n.text.KEY144,
						dataIndex: m.imageId.name,
						cell: {
							encodeHtml: false
						},
						renderer: function (value) {
							return '<div style="' +
								'background-size: contain;' +
								'background-repeat: no-repeat;' +
								'background-position: center;' +
								'height: 50px;' +
								'background-image: url(system/readImage.downmedia?imageType=ORIGINAL&imageId='
								+ value + ');"> </div>'
						}
					},
					{
						text: SDSC.i18n.text.KEY81,
						dataIndex: m.sortOrder.name,
						width: 100
					},
					{
						xtype: 'booleancolumn',
						text: SDSC.i18n.text.KEY127,
						dataIndex: m.active.name,
						trueText: SDSC.i18n.text.KEY103,
						falseText: SDSC.i18n.text.KEY192,
						width: 100
					},
					{
						xtype: 'datecolumn',
						text: SDSC.i18n.text.ZUL__AKTIVIERT_AM,
						dataIndex: m.changedAt.name,
						format: BC.utils.ComponentConstants.dateFormat.dateOnly,
						width: 140
					},
					{
						text: SDSC.i18n.text.ZUL__AKTIVIERT_VON,
						dataIndex: m.changedByUserName.name,
						flex: { grow: 1 }
					},
					{
						cell: {
							xtype: 'gridcell',
							encodeHtml: false
						},
						tpl: '<span class="  x-fal fa-arrow-right" ' +
							'style="padding-top:8px;padding-left:8px;float:left;font-size:18px;border:1px solid #eff2f0;border-radius:34px;width:34px;height:34px;cursor:pointer;margin-top:4px;">',
						flex: { grow: 1 }
					}
				]
			}()
		}
	]
});
