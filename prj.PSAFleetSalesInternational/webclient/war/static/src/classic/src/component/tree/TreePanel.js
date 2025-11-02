/**
 * Tree Grid
 *
 * @author ilja.meleskevic
 * @since 12/12/2023
 */
Ext.define('PSAFS.component.tree.TreePanel', {
	extend: 'Ext.tree.Panel',
	alias: 'widget.psafsTreeGrid',

	border: false,
	rowLines: true,
	rootVisible: false,


	/**
	 * @inheritDoc
	 */
	initComponent: function () {
		var me = this,
			columns = me.columns;

		// allow function type for columns property and implement default scope for this property
		if (Ext.isFunction(columns)) {
			columns = columns.call(me);
		}

		me.columns = columns;
		me.callParent(arguments);
	}
});