/**
 * HDSM tree panel component
 *
 * @author roman.klimes
 * @since 04.05.2020
 */
Ext.define('HDSM.component.tree.TreePanel', {
	extend: 'Ext.tree.Panel',

	alias: 'widget.hdsmTreePanel',

	/**
	 * @inheritDoc
	 */
	initComponent: function () {
		let me = this,
			columns = me.columns;

		// allow function type for columns property and implement default scope for this property
		if (Ext.isFunction(columns)) {
			columns = columns.call(me);
		}

		me.columns = columns;
		me.callParent(arguments);
	}
});