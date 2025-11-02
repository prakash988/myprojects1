/**
 * Main view model.
 *
 * @author priyanka.khatawate
 * @since 06.06.2019
 */
Ext.define('SDSC.view.main.MainViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscMainViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore'
	],

	stores: {
		salesmanComboStore: {
			type: 'bcKeyValueStore',
			url: 'system/readAvailableSalesmanList.json',
			proxy: {
				extraParams: {
					onlyActive: true
				}
			}
		}
	},

	formulas: {

		userActionPermissions: {
			bind: '{userSessionInfo}',
			/** @param {SDSC.session.UserSessionInfoOTO} val */
			get: function (val) {
				return val.userActionPermissions;
			}
		},

		userName: {
			bind: '{userSessionInfo}',
			/** @param {SDSC.session.UserSessionInfoOTO} val */
			get: function (val) {
				return val.displayName;
			}
		},
		keyMap: {
			bind: '{userActionPermissions}',
			/** @param {SDSC.session.UserActionPermissionsOTO}  val */
			get: function (val) {
				if (val.viewAdministrationConsolePermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					return {
						'CTRL+ALT+SHIFT+A': {
							handler: 'onAdminCommand',
							scope: 'self.controller'
						}
					}
				} else {
					return { "CTRL+ALT+SHIFT+A": null };
				}
			}
		}
	},

	data: {
		userSessionInfo: undefined,
		minimumContainerWidth: null,
		marqueeText: 'Das Activity Stream Widget soll die neuesten Aktivitäten der Mitglieder innerhalb des Community-Portals anzeigen. Zweck ist, die Nutzer auf diese neuen Inhalte und die geleisteten Beiträge der anderen Nutzer hinzuweisen. In der neuen Version wird dieses Widget den zentralen Raum der Startseite als erstes Element in der Mittelspalte einnehmen.Folgende Aktivitäten werden in diesem Widget aufgelistet:	Erstellung eines neuen Forum-Themas mit Hauptbeitrag	Thumbnail des Profilbilds des Autors	Text: <Vorname> <Nachname> (Vorname und Nachname verweisen auf die Profilseite des Nutzers) hat am <Datum> ein neues Thema im Forum erstellt:	Angabe des Titels des Themas, dieser ist verlinkt auf den Hauptbeitrag des Themas im Forum	Eine bestimmte Anzahl von Wörtern aus dem Hauptbeitrag, abschließend „... [mehr]“, dieser Text ist verlinkt auf den Hauptbeitrag des Themas im Forum'
	}
});