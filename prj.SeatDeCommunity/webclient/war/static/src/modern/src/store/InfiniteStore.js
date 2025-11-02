/**
 *
 * @author adam.dressler
 * @since 28.03.2019
 */
Ext.define('SDSC.store.InfiniteStore', {
	extend: 'BC.data.GridStore',
	alias: 'store.InfiniteStore',

	reload: function () {
		this.removeAll();
		this.page = 1;
		this.currentPage = 1;

		delete this.lastOptions;

		this.callParent(arguments);
	}

});