import connexion
import six

from swagger_server.models.list_response_model_preview import ListResponseModelPreview  # noqa: E501
from swagger_server.models.list_response_string import ListResponseString  # noqa: E501
from swagger_server import util


def list6(x_api_version=None, accept_language=None):  # noqa: E501
    """Lister les tags

     # noqa: E501

    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: ListResponseString
    """
    return 'do some magic!'


def list7(x_api_version=None, accept_language=None):  # noqa: E501
    """Lister les tags

     # noqa: E501

    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: ListResponseString
    """
    return 'do some magic!'


def models2(tag, page=None, limit=None, offset=None, sort=None, q=None, framework=None, min_downloads=None, max_downloads=None, x_api_version=None, accept_language=None):  # noqa: E501
    """Lister les modèles d&#x27;un tag

    Liste paginée. Pagination : page+limit ou offset+limit (v2). Formats : JSON, CSV, XML (en-tête Accept avec coefficients q). Réponse v2 avec liens HATEOAS et en-tête Link. # noqa: E501

    :param tag: 
    :type tag: str
    :param page: Numéro de page (à partir de 0). Exclusif avec offset.
    :type page: int
    :param limit: Taille de page, entre 1 et 100 (défaut 10).
    :type limit: int
    :param offset: Décalage (multiple de limit). Exclusif avec page. v2 uniquement.
    :type offset: int
    :param sort: Tri : champ,asc|desc (répétable, ex. sort&#x3D;name,asc&amp;sort&#x3D;downloads,desc). v2 uniquement. Champs : name, framework, version, downloads, publishDate
    :type sort: List[str]
    :param q: Recherche dans le nom et la description (v2)
    :type q: str
    :param framework: Filtre par framework (v2)
    :type framework: str
    :param min_downloads: Téléchargements minimum (v2)
    :type min_downloads: int
    :param max_downloads: Téléchargements maximum (v2)
    :type max_downloads: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: ListResponseModelPreview
    """
    return 'do some magic!'


def models3(tag, page=None, limit=None, offset=None, sort=None, q=None, framework=None, min_downloads=None, max_downloads=None, x_api_version=None, accept_language=None):  # noqa: E501
    """Lister les modèles d&#x27;un tag

    Liste paginée. Pagination : page+limit ou offset+limit (v2). Formats : JSON, CSV, XML (en-tête Accept avec coefficients q). Réponse v2 avec liens HATEOAS et en-tête Link. # noqa: E501

    :param tag: 
    :type tag: str
    :param page: Numéro de page (à partir de 0). Exclusif avec offset.
    :type page: int
    :param limit: Taille de page, entre 1 et 100 (défaut 10).
    :type limit: int
    :param offset: Décalage (multiple de limit). Exclusif avec page. v2 uniquement.
    :type offset: int
    :param sort: Tri : champ,asc|desc (répétable, ex. sort&#x3D;name,asc&amp;sort&#x3D;downloads,desc). v2 uniquement. Champs : name, framework, version, downloads, publishDate
    :type sort: List[str]
    :param q: Recherche dans le nom et la description (v2)
    :type q: str
    :param framework: Filtre par framework (v2)
    :type framework: str
    :param min_downloads: Téléchargements minimum (v2)
    :type min_downloads: int
    :param max_downloads: Téléchargements maximum (v2)
    :type max_downloads: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: ListResponseModelPreview
    """
    return 'do some magic!'
