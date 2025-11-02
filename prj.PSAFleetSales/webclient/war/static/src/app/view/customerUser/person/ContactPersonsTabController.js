/**
 * ContactPersonsTabController
 *
 * @author Sreeraj Rajappan
 * @since 08-03-2018
 */
Ext.define('PSAFS.view.customerUser.person.ContactPersonsTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsContactPersonsTabController',

	requires: [
		'BC.utils.CommonUtils'
	],

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mandantContext = vm.get('mandantContext'),
			contactPersonsColumnHolder = v.lookupReference('contactPersonsColumnHolder');

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'system/readContactPersons.json',
				params: {
					mandantContext: mandantContext
				},
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
				if (result.success) {

					var data = result.data,
						items = [];

					contactPersonsColumnHolder.removeAll();

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

						for (var i = 0; i < data.length; i++) {
							vm.set('contactPerson' + i, data[i]);
							var contactPersonItem = v.getContactPersonFormPanel();
							contactPersonItem.bindToRecord = 'contactPerson' + i;
							items.push(contactPersonItem);
						}

						contactPersonsColumnHolder.add(items);
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	}
});