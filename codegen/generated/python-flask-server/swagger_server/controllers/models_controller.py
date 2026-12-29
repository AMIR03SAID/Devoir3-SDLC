import connexion
import six

from swagger_server.models.api_error import ApiError  # noqa: E501
from swagger_server.models.model_create_request import ModelCreateRequest  # noqa: E501
from swagger_server.models.model_full import ModelFull  # noqa: E501
from swagger_server.models.model_update_request import ModelUpdateRequest  # noqa: E501
from swagger_server import util


def create2(body, x_api_version=None, accept_language=None):  # noqa: E501
    """Créer un modèle

    owner, name, framework et version sont obligatoires. # noqa: E501

    :param body: 
    :type body: dict | bytes
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: ModelFull
    """
    if connexion.request.is_json:
        body = ModelCreateRequest.from_dict(connexion.request.get_json())  # noqa: E501
    return 'do some magic!'


def create3(body, x_api_version=None, accept_language=None):  # noqa: E501
    """Créer un modèle

    owner, name, framework et version sont obligatoires. # noqa: E501

    :param body: 
    :type body: dict | bytes
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: ModelFull
    """
    if connexion.request.is_json:
        body = ModelCreateRequest.from_dict(connexion.request.get_json())  # noqa: E501
    return 'do some magic!'


def delete2(id, x_api_version=None, accept_language=None):  # noqa: E501
    """Supprimer un modèle

    Supprime aussi ses évaluations. Renvoie {\&quot;id\&quot;: ...}. # noqa: E501

    :param id: 
    :type id: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def delete3(id, x_api_version=None, accept_language=None):  # noqa: E501
    """Supprimer un modèle

    Supprime aussi ses évaluations. Renvoie {\&quot;id\&quot;: ...}. # noqa: E501

    :param id: 
    :type id: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def evaluations2(id, page=None, limit=None, offset=None, sort=None, metric=None, min_value=None, max_value=None, dataset_name=None, x_api_version=None, accept_language=None):  # noqa: E501
    """Lister les évaluations d&#x27;un modèle

    Liste paginée. Pagination : page+limit ou offset+limit (v2). Formats : JSON, CSV, XML (en-tête Accept avec coefficients q). Réponse v2 avec liens HATEOAS et en-tête Link. # noqa: E501

    :param id: 
    :type id: int
    :param page: Numéro de page (à partir de 0). Exclusif avec offset.
    :type page: int
    :param limit: Taille de page, entre 1 et 100 (défaut 10).
    :type limit: int
    :param offset: Décalage (multiple de limit). Exclusif avec page. v2 uniquement.
    :type offset: int
    :param sort: Tri : champ,asc|desc (répétable, ex. sort&#x3D;name,asc&amp;sort&#x3D;downloads,desc). v2 uniquement. Champs : metric, value, datasetName, publishDate
    :type sort: List[str]
    :param metric: Filtre par métrique : accuracy, f1, auc, rmse, mae (v2)
    :type metric: str
    :param min_value: Valeur minimum (v2)
    :type min_value: float
    :param max_value: Valeur maximum (v2)
    :type max_value: float
    :param dataset_name: Recherche dans le nom du jeu de données (v2)
    :type dataset_name: str
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def evaluations3(id, page=None, limit=None, offset=None, sort=None, metric=None, min_value=None, max_value=None, dataset_name=None, x_api_version=None, accept_language=None):  # noqa: E501
    """Lister les évaluations d&#x27;un modèle

    Liste paginée. Pagination : page+limit ou offset+limit (v2). Formats : JSON, CSV, XML (en-tête Accept avec coefficients q). Réponse v2 avec liens HATEOAS et en-tête Link. # noqa: E501

    :param id: 
    :type id: int
    :param page: Numéro de page (à partir de 0). Exclusif avec offset.
    :type page: int
    :param limit: Taille de page, entre 1 et 100 (défaut 10).
    :type limit: int
    :param offset: Décalage (multiple de limit). Exclusif avec page. v2 uniquement.
    :type offset: int
    :param sort: Tri : champ,asc|desc (répétable, ex. sort&#x3D;name,asc&amp;sort&#x3D;downloads,desc). v2 uniquement. Champs : metric, value, datasetName, publishDate
    :type sort: List[str]
    :param metric: Filtre par métrique : accuracy, f1, auc, rmse, mae (v2)
    :type metric: str
    :param min_value: Valeur minimum (v2)
    :type min_value: float
    :param max_value: Valeur maximum (v2)
    :type max_value: float
    :param dataset_name: Recherche dans le nom du jeu de données (v2)
    :type dataset_name: str
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def get2(id, x_api_version=None, accept_language=None):  # noqa: E501
    """Consulter un modèle (données complètes)

     # noqa: E501

    :param id: 
    :type id: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def get3(id, x_api_version=None, accept_language=None):  # noqa: E501
    """Consulter un modèle (données complètes)

     # noqa: E501

    :param id: 
    :type id: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def list2(page=None, limit=None, offset=None, sort=None, q=None, framework=None, tag=None, min_downloads=None, max_downloads=None, x_api_version=None, accept_language=None):  # noqa: E501
    """Lister / rechercher les modèles

    Liste paginée. Pagination : page+limit ou offset+limit (v2). Formats : JSON, CSV, XML (en-tête Accept avec coefficients q). Réponse v2 avec liens HATEOAS et en-tête Link. Tri par défaut : date de publication décroissante. # noqa: E501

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
    :param framework: Filtre : pytorch, tensorflow, sklearn, xgboost, other (v2)
    :type framework: str
    :param tag: Filtre par tag (v2)
    :type tag: str
    :param min_downloads: Téléchargements minimum (v2)
    :type min_downloads: int
    :param max_downloads: Téléchargements maximum (v2)
    :type max_downloads: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def list3(page=None, limit=None, offset=None, sort=None, q=None, framework=None, tag=None, min_downloads=None, max_downloads=None, x_api_version=None, accept_language=None):  # noqa: E501
    """Lister / rechercher les modèles

    Liste paginée. Pagination : page+limit ou offset+limit (v2). Formats : JSON, CSV, XML (en-tête Accept avec coefficients q). Réponse v2 avec liens HATEOAS et en-tête Link. Tri par défaut : date de publication décroissante. # noqa: E501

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
    :param framework: Filtre : pytorch, tensorflow, sklearn, xgboost, other (v2)
    :type framework: str
    :param tag: Filtre par tag (v2)
    :type tag: str
    :param min_downloads: Téléchargements minimum (v2)
    :type min_downloads: int
    :param max_downloads: Téléchargements maximum (v2)
    :type max_downloads: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def update2(body, id, x_api_version=None, accept_language=None):  # noqa: E501
    """Modifier partiellement un modèle

    La modification de owner est interdite (400). # noqa: E501

    :param body: 
    :type body: dict | bytes
    :param id: 
    :type id: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    if connexion.request.is_json:
        body = ModelUpdateRequest.from_dict(connexion.request.get_json())  # noqa: E501
    return 'do some magic!'


def update3(body, id, x_api_version=None, accept_language=None):  # noqa: E501
    """Modifier partiellement un modèle

    La modification de owner est interdite (400). # noqa: E501

    :param body: 
    :type body: dict | bytes
    :param id: 
    :type id: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    if connexion.request.is_json:
        body = ModelUpdateRequest.from_dict(connexion.request.get_json())  # noqa: E501
    return 'do some magic!'
