/**
 *
 * @author adam.dressler
 * @since 25.02.2019
 */
Ext.define('SDSC.view.systemMessage.SYSMSG20Dialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscSYSMSG20Dialog',

	requires: [
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'Ext.layout.VBox',
		'Ext.util.Base64',
		'SDSC.i18n'
	],

	controller: {
		xtype: 'controller'
	},

	viewModel: {
		data: {
			systemMessageId: null
		}
	},

	layout: 'vbox',

	padding: 20,

	height: 400,
	width: 800,

	bbar: [
		'->',
		{
			xtype: 'button',
			ui: 'action round',
			text: SDSC.i18n.text.OK,
			handler: function () {
				var vm = this.lookupViewModel(),
					me = this,
					systemMessageId = vm.get('systemMessageId');

				BC.utils.RequestUtils
					.ajax({
						url: 'system/confirmSystemMessage.json',
						params: {
							systemMessageId: systemMessageId
						}
					})
					.then(function (result) {
						if (result.success) {
							me.up('sdscSYSMSG20Dialog').destroy();
						} else {
							// view.setLoading(false);
						}
					})
					// .always(view.setLoading.bind(view, false))
					.done();
			}
		}
	],

	listeners: {
		painted: function () {
			var me = this,
				memberId = this.memberId;

			this.setItems([
				{
					xtype: 'container',
					html: '<div style="height: 250px;">' +
						'<p>Die Verbindlichen Teilnahmebedingungen zum SEAT Verk&auml;uferClub haben sich im Rahmen der neuen +Datenschutz-Grundverordnung (DSGVO)' +
						'zum 22.10.2018 ge&auml;ndert.</p>' +

						'<p>Hier die wichtigsten &Auml;nderungen im &Uuml;berblick:</p>' +

						'<ol class="numbered-list">' +
						'<li>Anpassungen beim Umgang der Teilnehmerdaten im Rahmen des SEAT Verk&auml;uferClubs</li>' +
						'<li>Aktualisierung der Bedingungen zur Ab- und Ummeldung im SEAT Verk&auml;uferClub <br> &rarr; Option &bdquo;Aus SEAT Verk&auml;uferClub' +
						'austreten&ldquo;' +
						'</li>' +
						'<li>Konkretisierung des Umgangs zur Pauschalversteuerung (steuerrechtlich relevante Grenze 10.000 EUR brutto)</li>' +
						'<li>Regelungen bei &bdquo;Versto&szlig;, T&auml;uschung oder Pooling&lsquo;&ldquo;</li>' +
						'</ol>' +
						'<p>Die vollst&auml;ndigen Teilnahmebedingungen zum SEAT Verk&auml;uferClub kannst Du '
						+ BC.utils.LinkUtils.generateLink('hier', function () {
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.PARTICIPATION.routeName + '/' + Ext.util.Base64.encode(Ext.JSON.encode({
								memberId: memberId
							})), true);

							me.destroy();
						}) + "</a> sowie jederzeit unter dem Men&uuml;punkt &bdquo;Meine Teilnahme&ldquo; einsehen. Alle &Auml;nderungen sind gelb markiert.</p></div>"
				}
			]);
		}
	}
});