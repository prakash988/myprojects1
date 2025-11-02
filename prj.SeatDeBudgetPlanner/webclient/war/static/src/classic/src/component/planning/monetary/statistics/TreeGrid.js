/**
 * Tree Grid
 *
 * @author priyanka.khatawate
 * @since 02-06-2020
 */
Ext.define('SDBP.component.planning.monetary.statistics.TreeGrid', {
	extend: 'Ext.tree.Panel',
	alias: 'widget.sdbpTreeGrid',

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