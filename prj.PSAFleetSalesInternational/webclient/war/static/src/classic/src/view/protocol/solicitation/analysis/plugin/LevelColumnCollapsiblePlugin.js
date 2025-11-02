/**
 * Collapsible Column Plugin
 *
 * @author petr.darbujan
 * @since 13.09.2023
 */
Ext.define('PSAFS.view.protocol.solicitation.analysis.plugin.LevelColumnCollapsiblePlugin', {
	extend: 'Ext.plugin.Abstract',
	alias: 'plugin.psafsLevelColumnCollapsiblePlugin',

	config: {
		collapsed: false
	},

	/**
	 * Init function
	 *
	 * @param {Ext.grid.column.Column} column
	 */
	init: function (column) {
		if (!column.isXType('gridcolumn')) {
			throw 'The ' + this.class.getName() + ' is designed only for the Ext.grid.column.Column';
		}

		if (this.getCmp() !== column) {
			this.setCmp(column);
		}

		column.menuDisabled = true;
		column.sortable = false;

		column.on({
			render: {fn: this.onRender, scope: this, single: true},
			headerclick: {fn: this.onHeaderClick, scope: this}
		});
	},

	onRender: function(){
		this.cmp.textEl.addCls('collapsible');
	},

	onHeaderClick: function (headercontainer, column, e, t) {
		let subColumns = Ext.clone(column.gridDataColumns);
		if (column.gridDataColumns.length === column.gridVisibleColumns.length) {
			for (let i = 1; i < subColumns.length; i++) {
				subColumns[i].hide();
			}
			this.cmp.textEl.addCls('collapsed');
		} else {
			let parentColumn = null;
			for (let i = 1; i < subColumns.length; i++) {
				subColumns[i].show();
				//if (!parentColumn){
					parentColumn = subColumns[i].up('gridcolumn');
					if (parentColumn.hidden){
						parentColumn.show();
					}
				//}

			}
			this.cmp.textEl.removeCls('collapsed');
		}

	}
});